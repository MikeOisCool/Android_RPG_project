package com.ouazzaniapps.felixquest.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ouazzaniapps.felixquest.DayPhase
import com.ouazzaniapps.felixquest.GameEvent
import com.ouazzaniapps.felixquest.GameViewModel
import com.ouazzaniapps.felixquest.Player
import com.ouazzaniapps.felixquest.enemy.Enemy
import com.ouazzaniapps.felixquest.item.Inventory
import com.ouazzaniapps.felixquest.item.ItemNamen

@Composable
fun GameScreenHoch(
    debugMode: Boolean,
    viewModel: GameViewModel,
    listState: LazyListState,
    dayPhase: DayPhase,
    onGameOver: () -> Unit,
    onInventory: () -> Unit,
    onShop: () -> Unit,
    onSaveGame: () -> Unit,
    onQuest: () -> Unit
) {
    val player by viewModel.player.collectAsState()
    val log by viewModel.log.collectAsState()
    val enemy by viewModel.enemy.collectAsState()
    val scrollState = rememberScrollState()
    var playerAttacks by remember { mutableStateOf(false) }
    var enemyAttacks by remember { mutableStateOf(false) }
    val rightBattleText by viewModel.rightBattleText.collectAsState()
    val leftBattleText by viewModel.leftBattleText.collectAsState()
    val centerBattleText by viewModel.centerBattleText.collectAsState()
    val attackInProgress by viewModel.attackInProgress.collectAsState()
    val canAttackOrFlee = isAttackOrFleeAllowed(
        attackInProgress,
        playerAttacks,
        enemyAttacks,
        player.isDead,
        enemy.hp <= 0
    )
    val onAttack = {
        handleAttackClick(
            canAttackOrFlee = canAttackOrFlee,
            tryAttackEnemy = viewModel::tryAttackEnemy,
            onPlayerAttackStarted = { playerAttacks = true }
        )
    }
    val onFlee = {
        handleFleeClick(
            canAttackOrFlee = canAttackOrFlee,
            fleeButtonClick = { viewModel.onEvent(GameEvent.Flee) }
        )
    }

    val potionAmount = getItemAmount(player = player, itemName = ItemNamen.HEILTRANK)
    val potionBigAmount = getItemAmount(player = player, itemName = ItemNamen.GROSSER_HEILTRANK)

    LogAutoScrollEffect(log, listState)

    GameOverEffect(
        isPlayerDead = player.isDead,
        onGameOver = onGameOver
    )

    BattleAnimationEffects(
        playerAttacks = playerAttacks,
        enemyAttacks = enemyAttacks,
        enemyHp = enemy.hp,
        onPlayerAttackFinished = { playerAttacks = false },
        onEnemyAttackStarted = { enemyAttacks = true },
        onEnemyAttackFinished = { enemyAttacks = false }
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
            .clip(RoundedCornerShape(48.dp))
            .background(Color(0xFF4CAF50))
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            GameLog(log = log, listState = listState, modifier = Modifier.height(110.dp))
            //Text("Spieler-Animation: $playerAttacks | Gegner-Animation: $enemyAttacks | Angriff läuft: $attackInProgress")

            PlayerStatsBlock(player = player)

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                GameActionButtons(
                    debugMode = debugMode,
                    canAttackOrFlee = canAttackOrFlee,
                    onInventory = onInventory,
                    onShop = onShop,
                    onQuest = onQuest,
                    onAttack = onAttack,
                    onTakeDamage = { viewModel.onEvent(GameEvent.TakeDamage()) },
                    onAddGold = { viewModel.onEvent(GameEvent.AddGold()) },
                    onHeal = { viewModel.onEvent(GameEvent.Heal()) },
                    onGainXp = { viewModel.onEvent(GameEvent.GainXp()) },
                    onUsePotion = { viewModel.onEvent(GameEvent.UsePotion) },
                    onUseBigPotion = { viewModel.onEvent(GameEvent.UseBigPotion) },
                    potionBigAmount = potionBigAmount,
                    potionAmount = potionAmount,
                    onSaveGame = { handleSaveGameClick(attackInProgress, playerDead = player.isDead, onSaveGame = onSaveGame) }
                )

                EnemyStatsBlockHoch(enemy = enemy)

                GameButtonHoch(
                    text = "Fliehen",
                    fontSize = 24.sp,
                    onClick = onFlee
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        BattleScene(
            layoutScene = BattleSceneLayout(
                playerOnGroundOffsetY = 110,
                playerAttackMoveX = 180,
                enemyOnGroundOffsetY = 110,
                enemyAttackMoveX = 180
            ),
            dayPhase = dayPhase,
            onQuestClick = onQuest,
            onInventoryClick = onInventory,
            layoutSky = BattleSkyLayout(
                sunSize = 56,
                cloudStartSize = 56,
                cloudCenterSize = 68,
                cloudStartOffsetX = 45,
                cloudStartOffsetY = 95,
                cloudCenterOffsetX = 30,
                cloudCenterOffsetY = 140
            ),
            player = player,
            playerName = player.name,
            playerHp = player.hp,
            playerMaxHp = player.maxHp,
            enemy = enemy,
            enemyHp = enemy.hp,
            enemyMaxHp = enemy.maxHp,
            playerAttacks = playerAttacks,
            enemyAttacks = enemyAttacks,
            rightBattleText = rightBattleText,
            leftBattleText = leftBattleText,
            centerBattleText = centerBattleText,
            centerBattleTextFontSize = 16.sp,
            onEnemyClick = onAttack,
            onSunClick = onFlee,
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(430.dp)
                .padding(bottom = 16.dp)
        )
    }
}


@Composable
fun GameActionButtons(
    debugMode: Boolean,
    canAttackOrFlee: Boolean,
    onInventory: () -> Unit,
    onShop: () -> Unit,
    onQuest: () -> Unit,
    onAttack: () -> Unit,
    onTakeDamage: () -> Unit,
    onAddGold: () -> Unit,
    onHeal: () -> Unit,
    onGainXp: () -> Unit,
    onUsePotion: () -> Unit,
    onUseBigPotion: () -> Unit,
    onSaveGame: () -> Unit,
    potionBigAmount: Int,
    potionAmount: Int
) {

    val attackButtonHeight = if (debugMode) 70.dp else 85.dp
    val normalButtonFontSize = if (debugMode) 18.sp else 20.sp
    val attackButtonFontSize = if (debugMode) 24.sp else 24.sp

    if (debugMode) {
        Row {
            GameButtonHoch(
                text = "Take Damage",
                onClick = { onTakeDamage() })

            GameButtonHoch(
                text = "Add Gold", onClick = onAddGold
            )
        }
    }
    Row {
        GameButtonHoch(
            text = "Quest",
            fontSize = normalButtonFontSize,
            onClick = onQuest
        )
        if (debugMode) {
            GameButtonHoch(
                text = "Heilen",
                onClick = onHeal
            )
        }
        GameButtonHoch(
            text = "Big Heal (${potionBigAmount})",
            fontSize = normalButtonFontSize,
            onClick = onUseBigPotion
        )
    }

    Row {
        if (debugMode) {
            GameButtonHoch(
                text = "XP sammeln", onClick = { onGainXp() })
        }
        GameButtonHoch(
            text = "Shop öffnen",
            fontSize = normalButtonFontSize,
            onClick = {
                onShop()
            })
        GameButtonHoch(
            text = "Spiel speichern",
            onClick = {
                onSaveGame()
            }
        )
    }

    Row(
        modifier = Modifier.padding(bottom = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        GameButtonHoch(
            text = "Heiltrank (${potionAmount})",
            fontSize = normalButtonFontSize,
            onClick = {
                onUsePotion()
            })

        GameButtonHoch(
            text = "Inventar öffnen",
            fontSize = normalButtonFontSize,
            onClick = {
                onInventory()
            })
    }
    GameButtonHoch(
        text = "Angreifen",
        fontSize = attackButtonFontSize,
        modifier = Modifier
            .fillMaxWidth(0.7f)
            .height(attackButtonHeight),
        containerColor = if (canAttackOrFlee) Color.Red else Color(0xff9e9e9e),
        onClick = onAttack
    )
}

@Composable
fun EnemyStatsBlockHoch(
    enemy: Enemy
) {
    Text("Gegner: ${enemy.name}", fontSize = 16.sp)
    Text("Level: ${enemy.level}")
    StatRow(label = "ATK:", value = "${enemy.attack}")
    StatRow(label = "DEF:", value = "${enemy.defense}")
    StatRow(label = "Crit Chance:", value = "${enemy.currentCritChance} %")
    StatRow(label = "Dodge Chance:", value = "${enemy.dodgeChance} %")

    Text("HP: ${enemy.hp}")

    HpBar(
        currentHp = enemy.hp,
        maxHp = enemy.maxHp,
        modifier = Modifier
            .fillMaxWidth()
            .height(16.dp)
            .padding(horizontal = 16.dp)
    )
}

@Composable
fun StatRow(label: String, value: String, labelWidth: Dp = 60.dp) {
    Row {
        Text(label, modifier = Modifier.width(labelWidth))
        Text(value)
    }
}

@Composable
fun PlayerStatsBlock(
    player: Player
) {

    Text(
        text = "Name: ${player.name} Level: ${player.level}", fontSize = 24.sp
    )
    Text(text = "HP: ${player.hp}/${player.maxHp} Gold: ${player.gold}", fontSize = 20.sp)

    HpBar(
        currentHp = player.hp,
        maxHp = player.maxHp,
        modifier = Modifier
            .fillMaxWidth()
            .height(16.dp)
            .padding(horizontal = 16.dp)
    )

    Text(
        text = "XP: ${player.xp}/${player.xpToNextLevel}", fontSize = 18.sp
    )

    Column {

        val defense = totalDefense(player)
        Row {
            Text("Angriff:", modifier = Modifier.width(120.dp))
            Text("${totalAttack(player)}")
        }
        Row {
            Text("Verteidigung:", modifier = Modifier.width(120.dp))
            Text("$defense")
        }
        Row {
            Text("Waffe:", modifier = Modifier.width(120.dp))
            Text(player.equippedWeapon?.name ?: "Keine")
        }
        Row {
            Text("Rüstung:", modifier = Modifier.width(120.dp))
            Text(player.equippedArmor?.name ?: "Keine")
        }
        Row {
            Text("Siege:", modifier = Modifier.width(120.dp))
            Text("${player.battlesWon}")
        }
    }
}


@Preview(
    name = "Game Screen Hoch", showBackground = true
)
@Composable
fun GameScreenHochPreview() {
    GameScreenHoch(
        debugMode = true,
        viewModel = GameViewModel(),
        listState = rememberLazyListState(),
        dayPhase = DayPhase.DAY,
        onGameOver = {},
        onInventory = {},
        onShop = {},
        onSaveGame = {},
        onQuest = {}
    )
}

@Preview(
    name = "Battle Scene", showBackground = true
)
@Composable
fun BattleScenePreview() {
    BattleScene(
        layoutScene = BattleSceneLayout(
            enemyOnGroundOffsetY = 17, playerOnGroundOffsetY = 17
        ),
        player = Player(
            name = "Felix",
            inventory = Inventory(items = emptyList()),
            hp = 80,
            gold = 0,
            isDead = false
        ),
        playerName = "Felix",
        playerHp = 80,
        playerMaxHp = 100,
        enemy = Enemy(
            name = "Wolf",
            hp = 20,
            maxHp = 30,
            level = 1,
            attack = 8,
            defense = 3,
            goldReward = 35,
            xpReward = 35
        ),
        enemyHp = 20,
        enemyMaxHp = 30
    )
}
