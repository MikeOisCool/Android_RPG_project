package com.ouazzaniapps.felixquest

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ouazzaniapps.felixquest.drop.DropManager
import com.ouazzaniapps.felixquest.drop.DropTable
import com.ouazzaniapps.felixquest.enemy.Enemy
import com.ouazzaniapps.felixquest.enemy.EnemyDamageResult
import com.ouazzaniapps.felixquest.enemy.EnemyFactory
import com.ouazzaniapps.felixquest.item.GameItems
import com.ouazzaniapps.felixquest.item.Inventory
import com.ouazzaniapps.felixquest.item.Item
import com.ouazzaniapps.felixquest.item.ItemNamen
import com.ouazzaniapps.felixquest.item.ItemType
import com.ouazzaniapps.felixquest.item.hasItemInInventory
import com.ouazzaniapps.felixquest.item.isEquippedItem
import com.ouazzaniapps.felixquest.item.isPotionStackFull
import com.ouazzaniapps.felixquest.item.isUniqueItemAlreadyInInventory
import com.ouazzaniapps.felixquest.item.isWeaponOrArmor
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class GameViewModel : ViewModel() {

    private val initialPlayer = Player(
        name = "Felix", hp = 100, maxHp = 100, attack = 10, inventory = Inventory(
            items = listOf(
                GameItems.healPotion.copy(amount = 2)
            )
        ), gold = 50, isDead = false, level = 1
    )
    private val _player = MutableStateFlow(initialPlayer)
    private val _log = MutableStateFlow<List<String>>(emptyList())
    private val _quest = MutableStateFlow(QuestName.allQuests)
    val quests: StateFlow<List<Quest>> = _quest

    val log: StateFlow<List<String>> = _log
    val player: StateFlow<Player> = _player
    private val playerDodgeChance = 10
    private val enemyDodgeChance = 15
    private val enemyCritChance = 15 // 15 Prozent Wahrscheinlichkeit
    private val playerCritMultiplier = 4
    private val enemyCritMultiplier = 2
    private val playerCritChance = 20 /* 20 Prozent Wahrscheinlichkeit */


    private val baseHeal = 25
    private var healingJob: Job? = null
    private var enemyDefeatedJob: Job? = null
    private val _enemy = MutableStateFlow(
        EnemyFactory.createRandomEnemy(_player.value.level)
    )
    private val _leftBattleText = MutableStateFlow<String?>(null)
    val leftBattleText: StateFlow<String?> = _leftBattleText
    private val _rightBattleText = MutableStateFlow<String?>(null)
    val rightBattleText: StateFlow<String?> = _rightBattleText
    private val _centerBattleText = MutableStateFlow<String?>(null)
    val centerBattleText: StateFlow<String?> = _centerBattleText
    val enemy: StateFlow<Enemy> = _enemy
    private var clearCenterTextJob: Job? = null
    private var clearHitTextJob: Job? = null
    private val _attackInProgress = MutableStateFlow(false)
    val attackInProgress: StateFlow<Boolean> = _attackInProgress
    private var healingInProgress = false
    private val _elapsedSeconds = MutableStateFlow(0)
    val elapsedSeconds: StateFlow<Int> = _elapsedSeconds
    fun advanceGameTime() {
        _elapsedSeconds.value++
    }

    fun startGame(name: String) {
        _player.value = initialPlayer.copy(name = name)
        _elapsedSeconds.value = 0
    }

    fun createGameSave(): GameSave {
        return GameSave(
            player = _player.value,
            enemy = _enemy.value,
            quests = _quest.value,
            log = _log.value,
            elapsedSeconds = _elapsedSeconds.value
        )
    }

    fun restoreGame(gameSave: GameSave) {
        clearRunningGameActions()
        _player.value = gameSave.player
        _enemy.value = gameSave.enemy
        _log.value = gameSave.log
        _quest.value = gameSave.quests
        _elapsedSeconds.value = gameSave.elapsedSeconds
    }

    private fun clearRunningGameActions() {
        healingJob?.cancel()
        enemyDefeatedJob?.cancel()
        clearCenterTextJob?.cancel()
        clearHitTextJob?.cancel()

        healingJob = null
        enemyDefeatedJob = null
        clearCenterTextJob = null
        clearHitTextJob = null

        healingInProgress = false
        _attackInProgress.value = false

        _leftBattleText.value = null
        _rightBattleText.value = null
        _centerBattleText.value = null
    }

    private fun handleMagicPotionDrop() {
        repeat(2) {
            val potion = DropTable.rollMagicPotion()
            if (potion != null) {
                applyDrop(potion)
            }
        }
    }

    fun onEvent(event: GameEvent) {

        when (event) {
            is GameEvent.TakeDamage -> {

                applyEvent(event)
                addLog("${_player.value.name} hat ${_player.value.hp} HP übrig")
                if (_player.value.isDead) {
                    addLog("\uD83D\uDC80 ${_player.value.name} ist gestorben")
                    addLog("${_player.value.name} hat das Level ${_player.value.level} erreicht und hat ${_player.value.xp} XP! Sein Gold: ${_player.value.gold}")
                }
            }

            is GameEvent.AddGold -> {
                applyEvent(event)
                addLog("\uD83D\uDCB0 ${_player.value.name} hat ${_player.value.gold} Gold")
            }

            is GameEvent.UsePotion -> {
                usePotionWithLogs(
                    event, ItemNamen.HEILTRANK, "kleinen", "Der kleine", "Ein"
                )
            }

            is GameEvent.UseBigPotion -> {
                usePotionWithLogs(
                    event, ItemNamen.GROSSER_HEILTRANK, "großen", "Großer", "Einen großen"
                )
            }

            is GameEvent.Heal -> {
                handleHeal(event)
            }

            is GameEvent.EquipWeapon -> {
                applyEvent(event)

                val totalAttack = _player.value.attack + (_player.value.equippedWeapon?.damage ?: 0)

                addLog(
                    "⚔️ ${_player.value.equippedWeapon?.name} ausgerüstet! Angriff: $totalAttack"
                )
            }

            is GameEvent.EquipArmor -> {
                applyEvent(event)

                val armorDefense = event.armor.defense
                addLog("🛡️ Rüstung: ${event.armor.name} mit +$armorDefense Verteidigung ausgerüstet")
            }

            is GameEvent.Flee -> {

                val goldVorher = _player.value.gold
                applyEvent(event)
                if (_player.value.gold == goldVorher) {
                    addLog("\uD83D\uDCB8 Nicht genug Gold zum Fliehen!")
                } else {
                    addLog("${_player.value.name} rennt davon, vor dem Kampf!")

                    val nextEnemy = EnemyFactory.createRandomEnemy(
                        _player.value.level,
                        dayPhase = calculateDayPhase(_elapsedSeconds.value)
                    )
                    _enemy.value = nextEnemy

                    addLog("\uD83D\uDC79 Neuer Gegner erscheint: ${nextEnemy.name} mit ${nextEnemy.hp} HP!")
                }
            }

            is GameEvent.GainXp -> {
                val levelVorher = _player.value.level
                applyEvent(event)
                if (_player.value.level > levelVorher) {
                    addLog("⭐ LEVEL UP! ${_player.value.name} ist jetzt Level ${_player.value.level}!")
                    addLog("💪 Max HP: ${_player.value.maxHp}")
                } else {
                    addLog("🔥 ${_player.value.name} hat ${_player.value.xp}/${_player.value.xpToNextLevel} XP")
                }
            }

            is GameEvent.AttackEnemy -> {
                if (!canStartAttack()) return

                _attackInProgress.value = true

                val enemyName = enemy.value.name
                addLog("⚔️ Angriff auf $enemyName gestartet")
                handleAttackEnemy()
            }

            is GameEvent.RemoveInventoryItem -> {
                val item = event.item.name
                applyEvent(event)
                addLog("❌ $item entfernt")
            }

            is GameEvent.UnequipArmor -> {
                val armorName = _player.value.equippedArmor?.name ?: "keine"
                applyEvent(event)
                addLog("🛡️ Rüstung: $armorName abgelegt")
            }

            is GameEvent.UnequipWeapon -> {
                val weaponName = _player.value.equippedWeapon?.name ?: "keine"
                applyEvent(event)
                addLog("⚔️ Waffe: $weaponName abgelegt")
            }

            is GameEvent.BuyItem -> {
                handleBuyItem(event)
            }

            is GameEvent.SellItem -> {
                handleSellItem(event)
            }

            is GameEvent.StartQuest -> {
                _quest.value = _quest.value.map { quest ->
                    if (quest.targetEnemyName == event.quest.targetEnemyName) {
                        quest.copy(isStarted = true)
                    } else {
                        quest
                    }
                }
            }

            is GameEvent.UseMagicPotion -> {
                if (_player.value.isDead || _attackInProgress.value) return

                val playerBefore = _player.value
                applyEvent(event)

                if (_player.value != playerBefore) {
                    addLog("🧪 ${event.itemName} getrunken!")
                } else {
                    addLog("🧪 Trank nicht vorhanden oder Wirkung bereits vollständig aktiv.")
                }
            }
        }
    }

    private fun handleHeal(event: GameEvent.Heal) {
        if (healingInProgress) {
            addLog("💁 Heilung läuft bereits!")
            return
        }

        healingJob?.cancel()
        healingInProgress = true

        healingJob = viewModelScope.launch {
            try {
                addLog("💚 Heilung startet...")
                delay(1000)

                val oldHp = _player.value.hp

                if (oldHp >= _player.value.maxHp) {
                    addLog("💚 Bereits volle HP!")
                    return@launch
                }
                if (_player.value.gold < event.amount) {
                    addLog("💰 Nicht genug Gold zum Heilen!")
                    return@launch
                }

                applyEvent(event)

                val newHp = _player.value.hp
                val healedAmount = newHp - oldHp

                addLog("💚 +$healedAmount HP geheilt")
                addLog("💁 ${_player.value.name} hat jetzt $newHp/${_player.value.maxHp} HP")

            } finally {
                healingInProgress = false
            }
        }
    }

    private fun handleSellItem(event: GameEvent.SellItem) {
        val sellPriceItem = sellPrice(event.item, _player.value.level)
        val isWeaponOrArmor = isWeaponOrArmor(event.item)
        val isEquipped = isEquippedItem(event.item, _player.value)

        if (!hasItemInInventory(event.item, _player.value.inventory)) {
            addLog("🎒 ${event.item.name} ist nicht im Inventar")
        } else if (isWeaponOrArmor && isEquipped) {
            addLog(equippedItemSellBlockedLog(event.item))
        } else {

            applyEvent(event)
            addLog(sellItemLog(event.item, sellPriceItem))
        }
    }

    private fun handleBuyItem(
        event: GameEvent.BuyItem
    ) {
        val price = buyPrice(event.item, _player.value.level)
        val result = applyEvent(event)

        if (result.status == "FULL_POTION_STACK") {
            addLog("🎒 ${event.item.name} ist schon voll")
        }

        if (result.status == "ALREADY_IN_INVENTORY"
        ) {
            addLog("🎒 ${event.item.name} ist schon im Inventar")
        }
        if (result.status == "NOT_ENOUGH_GOLD") {
            addLog("💰 Nicht genug Gold für ${event.item.name}!")
        }

        if (result.status == null) {
            addLog(buyItemLog(event.item, price))
        }
    }


    private fun canStartAttack(): Boolean {
        return !_attackInProgress.value && !_player.value.isDead && _enemy.value.hp > 0
    }

    fun tryAttackEnemy(): Boolean {
        if (!canStartAttack()) return false

        onEvent(GameEvent.AttackEnemy)
        return true
    }

    private fun usePotionWithLogs(
        event: GameEvent,
        itemName: String,
        emptyLogText: String,
        fullHpLogText: String,
        usedLogText: String
    ) {
        val potionAmount = player.value.inventory.items.find { it.name == itemName }?.amount ?: 0

        if (potionAmount <= 0) {
            addLog("🧪 Keine $emptyLogText Tränke mehr!")
            return
        }
        val oldHp = _player.value.hp
        if (_player.value.hp >= _player.value.maxHp) {
            addLog("❤️ $fullHpLogText Heiltrank hat keinen Effekt! HP ist bereits voll")
            return
        }
        applyEvent(event)
        val healAmount = _player.value.hp - oldHp

        addLog("❤️ $usedLogText Heiltrank verwendet! ${_player.value.name} erhält $healAmount HP")
    }

    private fun handleAttackEnemy() {

        val currentEnemy = _enemy.value
        val player = _player.value

        val guaranteedCrit = player.guaranteedCritsRemaining > 0
        val unavoidableAttack = player.unavoidableAttacksRemaining > 0

        _player.value = player.copy(
            guaranteedCritsRemaining =
                (player.guaranteedCritsRemaining - 1).coerceAtLeast(0),
            unavoidableAttacksRemaining =
                (player.unavoidableAttacksRemaining - 1).coerceAtLeast(0)
        )

        val enemyDodged = !unavoidableAttack && chance(enemyDodgeChance)

        if (enemyDodged) {
            addLog(
                dodgeLog(
                    defenderName = currentEnemy.name,
                    attackerName = _player.value.name
                )
            )
            _rightBattleText.value = "💨 Dodge"
            enemyAttacksPlayer(currentEnemy)
            clearHitTextJob = clearTextLater(job = clearHitTextJob) {
                _rightBattleText.value = null
                _leftBattleText.value = null
            }
            _attackInProgress.value = false
            return
        }

        val damagedEnemyResult = playerAttacksEnemy(
            currentEnemy,
            guaranteedCrit
        )
        val updatedEnemy = damagedEnemyResult.enemy


        if (updatedEnemy.hp <= 0) {
            _rightBattleText.value = "${damagedEnemyResult.damage} 💀 Tod"
            _leftBattleText.value = "Sieg!!!\n \uD83D\uDCB0 +${currentEnemy.goldReward} Gold\n" +
                    "\uD83D\uDD25 +${currentEnemy.xpReward} XP"


            enemyDefeatedJob?.cancel()
            enemyDefeatedJob = viewModelScope.launch {
                try {
                    delay(1000)
                    handleEnemyDefeated(currentEnemy)
                } finally {

                    _attackInProgress.value = false
                }
            }
            return
        }

        enemyAttacksPlayer(updatedEnemy)
        _attackInProgress.value = false
    }

    private fun enemyAttacksPlayer(updatedEnemy: Enemy) {

        val player = _player.value

        val guaranteedDodge = player.guaranteedDodgesRemaining > 0
        val critProtected = player.critProtectionRemaining > 0

        _player.value = player.copy(
            guaranteedDodgesRemaining =
                (player.guaranteedDodgesRemaining - 1).coerceAtLeast(0),
            critProtectionRemaining =
                (player.critProtectionRemaining - 1).coerceAtLeast(0)
        )

        val playerDodged = guaranteedDodge || chance(playerDodgeChance)

        if (playerDodged) {
            addLog(
                dodgeLog(
                    defenderName = _player.value.name,
                    attackerName = updatedEnemy.name
                )
            )
            _leftBattleText.value = "💨 Dodge"
            clearHitTextJob = clearTextLater(job = clearHitTextJob) {
                _leftBattleText.value = null
                _rightBattleText.value = null
            }
            return
        }

        val defense = _player.value.equippedArmor?.defense ?: 0

        val attackEnemyDamageResult = calculateDamage(
            attackDamage = updatedEnemy.attack,
            critChance = if (critProtected) 0 else enemyCritChance,
            critMultiplier = enemyCritMultiplier
        )

        val finalEnemyDamage = calculateDamageAfterDefense(
            incomingDamage = attackEnemyDamageResult.amount,
            defenderDefense = defense
        )

        val logMessage = damageLog(
            attackerName = updatedEnemy.name,
            targetName = _player.value.name,
            damage = finalEnemyDamage,
            isCritical = attackEnemyDamageResult.isCritical
        )
        _leftBattleText.value = if (attackEnemyDamageResult.isCritical) {
            "💥 $finalEnemyDamage KRIT"
        } else {
            "$finalEnemyDamage DMG"
        }
        clearHitTextJob = clearTextLater(job = clearHitTextJob, delayMillis = 1000) {
            _leftBattleText.value = null
            _rightBattleText.value = null
        }
        addLog(logMessage)
        onEvent(
            GameEvent.TakeDamage(finalEnemyDamage)
        )
        if (_player.value.isDead) {
            _leftBattleText.value = "$finalEnemyDamage 💀 Tod"
            _rightBattleText.value = "Sieg"
        }
    }

    private fun playerAttacksEnemy(
        currentEnemy: Enemy,
        guaranteedCrit: Boolean = false
    ): EnemyDamageResult {

        val weaponBonus = _player.value.equippedWeapon?.damage ?: 0
        val playerAttack = calculateAttack(
            baseAttack = _player.value.attack,
            weaponBonus = weaponBonus
        )

        val playerDamageResult = calculateDamage(
            attackDamage = playerAttack,
            critChance = if (guaranteedCrit) 100 else playerCritChance,
            critMultiplier = playerCritMultiplier
        )

        val damagedEnemyResult = damageEnemy(
            enemy = currentEnemy,
            attackDamage = playerDamageResult.amount
        )
        _enemy.value = damagedEnemyResult.enemy

        val logMessage = damageLog(
            attackerName = _player.value.name,
            targetName = currentEnemy.name,
            damage = damagedEnemyResult.damage,
            isCritical = playerDamageResult.isCritical
        )
        _rightBattleText.value = if (playerDamageResult.isCritical) {
            "💥 ${damagedEnemyResult.damage} KRIT"
        } else {
            "${damagedEnemyResult.damage} DMG"
        }

        clearHitTextJob = clearTextLater(job = clearHitTextJob, delayMillis = 1000) {
            _rightBattleText.value = null
            _leftBattleText.value = null
        }

        addLog(logMessage)

        return damagedEnemyResult
    }

    private fun clearTextLater(
        job: Job?,
        delayMillis: Long = 1000,
        clearAction: () -> Unit
    ): Job {
        job?.cancel()
        return viewModelScope.launch {
            delay(delayMillis)
            clearAction()
        }
    }

    private fun handleEnemyDefeated(enemy: Enemy) {
        if (_player.value.isDead) return

        _player.value = _player.value.copy(
            battlesWon = _player.value.battlesWon + 1
        )

        addLog("🏆 ${enemy.name} wurde besiegt!")

        _quest.value = _quest.value.map { quest ->
            updateQuestProgress(enemy, quest)
        }

        handlePotionDrops()
        handleMagicPotionDrop()
        handleEquipmentDrops()
        rewardPlayer(enemy)
        spawnNextEnemy()
    }

    private fun updateQuestProgress(
        enemy: Enemy,
        questName: Quest
    ): Quest {
        if (_player.value.isDead) return questName

        val updatedQuest = advanceQuestProgress(questName, enemy.name)
        if (updatedQuest == questName) return questName

        if (updatedQuest.isCompleted) {
            addLog("❤️ Quest: ${updatedQuest.title} ist abgeschlossen! Du hast ${updatedQuest.currentAmount} von ${updatedQuest.targetAmount} besiegt.")

            applyEvent(GameEvent.GainXp(updatedQuest.xpReward))
            applyEvent(GameEvent.AddGold(updatedQuest.goldReward))

            addLog("Quest Belohnung 💰 +${updatedQuest.goldReward} Gold")
            addLog("Quest Belohnung 🔥 +${updatedQuest.xpReward} XP")

            questRewardWeapon(updatedQuest)?.let { weapon ->
                applyDrop(weapon)
            }

            return prepareNextLevelQuest(updatedQuest)
        } else {
            addLog("❤️ Quest: ${updatedQuest.title} (${updatedQuest.currentAmount}/${updatedQuest.targetAmount})")
            return updatedQuest
        }
    }

    private fun rewardPlayer(enemy: Enemy) {
        if (_player.value.isDead) return

        val levelVorher = _player.value.level

        applyEvent(GameEvent.AddGold(enemy.goldReward))
        applyEvent(GameEvent.GainXp(enemy.xpReward))

        addLog("💰 +${enemy.goldReward} Gold")
        addLog("🔥 +${enemy.xpReward} XP")

        if (_player.value.level > levelVorher) {
            _centerBattleText.value =
                "❤\uFE0F LEVEL UP! ${_player.value.name} ist jetzt Level ${_player.value.level}!"
            clearCenterTextJob = clearTextLater(job = clearCenterTextJob, 2500) {
                _centerBattleText.value = null
            }
            addLog(
                "⭐ LEVEL UP! ${
                    _player.value.name
                } ist jetzt Level ${_player.value.level}!"
            )
            addLog("💪 Max HP: ${_player.value.maxHp}")
            addLog(
                "❤️ HP vollständig aufgefüllt: ${
                    _player.value.hp
                }/${_player.value.maxHp}"
            )
        } else {
            addLog(
                "🔥 XP: ${_player.value.xp}/${
                    _player.value.xpToNextLevel
                }"
            )
        }
    }

    private fun handleEquipmentDrops() {

        val weaponDrop = DropTable.rollWeapon(_player.value.level)

        val armorDrop = DropTable.rollArmor(_player.value.level)


        weaponDrop?.let { item ->
            applyDrop(item)
        }
        armorDrop?.let { item ->
            applyDrop(item)
        }
    }

    private fun handlePotionDrops() {

        DropTable.rollHealPotion()?.let { applyDrop(it) }
        DropTable.rollBigHealPotion()?.let { applyDrop(it) }

        if (DropTable.rollHealDrop()) {
            healDrop()
        }
    }

    private fun spawnNextEnemy() {
        if (_player.value.isDead) return
        val nextEnemy = EnemyFactory.createRandomEnemy(
            _player.value.level,
            dayPhase = calculateDayPhase(_elapsedSeconds.value)
        )
        _enemy.value = nextEnemy

        addLog("👹 Ein neuer Gegner erscheint: ${nextEnemy.name} (${nextEnemy.hp} HP)!")
    }

    private fun healDrop() {

        val healDropValue = calculateItemHeal(baseHeal, _player.value.level)
        val healedHp = (_player.value.hp + healDropValue).coerceAtMost(_player.value.maxHp)
        _player.value = _player.value.copy(
            hp = healedHp
        )
        addLog(
            "❤️ ${
                _player.value.name
            } erhält $healDropValue HP nach dem Kampf!"
        )
    }

    private fun applyDrop(item: Item) {

        val hadItemBefore = _player.value.inventory.items.any { inventoryItem ->
            inventoryItem.name == item.name
        }

        val result = when (item.type) {
            ItemType.WEAPON, ItemType.ARMOR -> DropManager.dropUniqueItem(_player.value, item)
            ItemType.POTION -> DropManager.dropStackableItem(_player.value, item)
            ItemType.WEAPONQUEST -> DropManager.dropUniqueItem(_player.value, item)
        }
        _player.value = result.player

        val isEquipment = item.type == ItemType.WEAPON ||
                item.type == ItemType.WEAPONQUEST ||
                item.type == ItemType.ARMOR

        if (isEquipment && !hadItemBefore) {
            _centerBattleText.value = "🎁 ${item.name} gefunden!"
            clearCenterTextJob = clearTextLater(job = clearCenterTextJob, 2500) {
                _centerBattleText.value = null
            }
        }


        result.logs.forEach {
            addLog(it)
        }
    }

    private fun addLog(message: String) {
        _log.value = (_log.value + message).takeLast(1000)
        //Log.d("LOG", "Loggröße: ${_log.value.size} | letzter Eintrag: $message")
    }

    fun fillPreviewLog() {
        repeat(10) {
            addLog("Logeintrag ${it + 1}")
        }
    }

    private fun applyEvent(event: GameEvent): EventResult {

        val results = handleEvent(_player.value, event)
        _player.value = results.player
        return results
    }

    fun resetGame() {
        clearRunningGameActions()
        _player.value = initialPlayer.copy(name = _player.value.name)
        _enemy.value = EnemyFactory.createRandomEnemy(_player.value.level)
        _log.value = emptyList()
        _elapsedSeconds.value = 0
        _quest.value = QuestName.allQuests
    }
}

