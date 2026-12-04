package com.ouazzaniapps.felixquest

import com.ouazzaniapps.felixquest.item.GameItems
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse


class GameViewModelTest {

    @Test
    fun fullHealPotionNoGold() {
        val viewModel = GameViewModel()

        repeat(5) {
            viewModel.onEvent(GameEvent.BuyItem(GameItems.healPotion))
        }
        repeat(3) {
            viewModel.onEvent(GameEvent.BuyItem(GameItems.healPotion.copy(itemPrice = 0)))
        }
        viewModel.onEvent(GameEvent.BuyItem(GameItems.healPotion))

        val resultMessage = viewModel.log.value.last()

        assertEquals("🎒 ${GameItems.healPotion.name} ist schon voll", resultMessage)
        assertEquals(0, viewModel.player.value.gold)

    }

    @Test
    fun buyItemWithOutEnoughGold() {
        val viewModel = GameViewModel()

        repeat(6) {
            viewModel.onEvent(GameEvent.BuyItem(GameItems.healPotion))
        }
        val results = viewModel.log.value.last()

        assertEquals(0, viewModel.player.value.gold)
        assertEquals("💰 Nicht genug Gold für ${GameItems.healPotion.name}!", results)

    }

    @Test
    fun buyPotionUpdatesInventoryGoldAndLog() {
        val viewModel = GameViewModel()

        repeat(5) {
            viewModel.onEvent(GameEvent.BuyItem(GameItems.healPotion))
        }
        val updatedPlayer = viewModel.player.value
        val potion = updatedPlayer.inventory.items.single { it.name == GameItems.healPotion.name }
        assertEquals(7, potion.amount)
        assertEquals(GameItems.healPotion.name, potion.name)
        assertEquals(0, updatedPlayer.gold)
        assertTrue(viewModel.log.value.last().contains("10 Gold"))
    }

    @Test
    fun sellingPotionUpdatesGoldInventoryAndLog() {
        val viewModel = GameViewModel()
        val playerGold = viewModel.player.value.gold
        viewModel.onEvent(GameEvent.SellItem(GameItems.healPotion))
        val playerInventory = viewModel.player.value.inventory.items
        val inventoryHealPotionAmount =
            playerInventory.first { it.name == GameItems.healPotion.name }.amount
        val lastLog = viewModel.log.value.last()
        assertEquals(playerGold + 5, viewModel.player.value.gold)
        assertTrue(lastLog.contains("Du verkaufst ${GameItems.healPotion} für den Preis von 5 Gold"))
        assertEquals(1, inventoryHealPotionAmount)
    }

    @Test
    fun stackFullPotion() {
        val viewModel = GameViewModel()

        repeat(8) {
            viewModel.onEvent(GameEvent.BuyItem(GameItems.healPotion.copy(itemPrice = 0)))
        }
        viewModel.onEvent(GameEvent.BuyItem(GameItems.healPotion))

        val lastLog = viewModel.log.value.last()

        assertTrue(lastLog.contains("voll"))

    }

    @Test
    fun buyUniqueItemAlreadyInInventoryWritesLog() {
        val viewModel = GameViewModel()

        viewModel.onEvent(GameEvent.BuyItem(GameItems.woodWeapon))
        viewModel.onEvent(GameEvent.BuyItem(GameItems.woodWeapon))

        val lastLog = viewModel.log.value.last()

        assertTrue(lastLog.contains("schon im Inventar"))
    }

    @Test
    fun sellEquippedWeaponWritesLog() {
        val viewModel = GameViewModel()
        viewModel.onEvent(GameEvent.BuyItem(GameItems.woodWeapon))
        viewModel.onEvent(GameEvent.EquipWeapon(GameItems.woodWeapon))
        viewModel.onEvent(GameEvent.SellItem(GameItems.woodWeapon))

        val lastLog = viewModel.log.value.last()

        assertTrue(lastLog.contains("${GameItems.woodWeapon} zuerst ab"))
    }

    @Test
    fun attackEnemyDoesNothingWhenPlayerIsDead() {
        val viewModel = GameViewModel()

        viewModel.onEvent(GameEvent.TakeDamage(amount = 1001))

        val logSizeBeforeAttack = viewModel.log.value.size

        viewModel.onEvent(GameEvent.AttackEnemy)

        assertEquals(logSizeBeforeAttack, viewModel.log.value.size)
    }

    @Test
    fun resetGameResetsStartedQuests() {
        val wolfQuest = QuestName.allQuests.first {
            it.targetEnemyName == "Wolf"
        }

        val viewModel = GameViewModel()

        viewModel.onEvent(GameEvent.StartQuest(QuestName.allQuests.first()))
        viewModel.onEvent(GameEvent.StartQuest(QuestName.allQuests.last()))
        viewModel.onEvent(GameEvent.StartQuest(wolfQuest))

        viewModel.resetGame()

        assertTrue(viewModel.quests.value.none { it.isStarted })
    }

    @Test
    fun startQuestStartsOnlySelectedQuest() {
        val goblinQuest = QuestName.allQuests.first { it.targetEnemyName == "Goblin" }

        val viewModel = GameViewModel()


        viewModel.onEvent(GameEvent.StartQuest(goblinQuest))

        assertTrue(viewModel.quests.value.first { it.targetEnemyName == "Goblin" }.isStarted)
        assertFalse(viewModel.quests.value.first { it.targetEnemyName == "Stier" }.isStarted)
    }

    @Test
    fun cannotFleeWithNotEnoughGold() {
        val viewModel = GameViewModel()

        repeat(3) {
            viewModel.onEvent(GameEvent.Flee)
        }
        val lastLog = viewModel.log.value.last()
        assertEquals("\uD83D\uDCB8 Nicht genug Gold zum Fliehen!", lastLog)
    }

    @Test
    fun canFleeWithEnoughGold() {
        val viewModel = GameViewModel()
        viewModel.onEvent(GameEvent.Flee)

        val allLog = viewModel.log.value
        assertTrue(allLog.any { it.contains("rennt davon, vor dem Kampf!")})
    }
}

