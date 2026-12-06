package com.ouazzaniapps.felixquest.ui

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.ouazzaniapps.felixquest.DayPhase
import com.ouazzaniapps.felixquest.Player
import com.ouazzaniapps.felixquest.R
import com.ouazzaniapps.felixquest.enemy.Enemy
import com.ouazzaniapps.felixquest.item.Inventory
import com.ouazzaniapps.felixquest.item.ItemNamen


data class BattleSceneLayout(
    val hpHeaderBackgroundOffsetY: Int = 10,
    val battleHpHeaderOffsetY: Int = 0,
    val playerOnGroundOffsetY: Int = 0,
    val playerAttackMoveX: Int = 0,
    val enemyOnGroundOffsetY: Int = 0,
    val enemyVisualOffsetY: Dp = 5.dp,
    val enemyAttackMoveX: Int = 0
)

data class BattleSkyLayout(
    val sunOffsetX: Int = 0,
    val sunOffsetY: Int = -40,
    val cloudStartOffsetX: Int = 40,
    val cloudStartOffsetY: Int = 58,
    val cloudCenterOffsetY: Int = 72,
    val cloudCenterOffsetX: Int = 0,
    val sunSize: Int = 40,
    val cloudStartSize: Int = 20,
    val cloudCenterSize: Int = 27
)

@Composable
fun BattleScene(
    layoutScene: BattleSceneLayout = BattleSceneLayout(),
    layoutSky: BattleSkyLayout = BattleSkyLayout(),
    dayPhase: DayPhase = DayPhase.DAY,
    player: Player,
    playerName: String,
    playerHp: Int,
    playerMaxHp: Int,
    enemy: Enemy,
    enemyHp: Int,
    enemyMaxHp: Int,
    rightBattleText: String? = null,
    leftBattleText: String? = null,
    centerBattleText: String? = null,
    centerBattleTextFontSize: TextUnit = 18.sp,
    playerAttacks: Boolean = false,
    enemyAttacks: Boolean = false,
    onEnemyClick: () -> Unit = {},
    onSunClick: () -> Unit = {},
    onQuestClick: () -> Unit = {},
    onInventoryClick: () -> Unit = {},
    modifier: Modifier = Modifier
        .width(400.dp)
        .height(230.dp)
) {

    val targetSkyColor = when (dayPhase) {
        DayPhase.DAY -> Color(0xFF81D4FA)
        DayPhase.DUSK -> Color(0xFFFFAB91)
        DayPhase.NIGHT -> Color(0xFF263859)
        DayPhase.DAWN -> Color(0xFFCEB9E8)
    }

    val skyColor by animateColorAsState(
        targetValue = targetSkyColor, label = "skyColor",
        animationSpec = tween(durationMillis = 10_000)
    )


    Box(
        modifier = modifier
            .clip(RoundedCornerShape(32.dp))
            .background(skyColor)

    ) {
        Box(
            modifier = Modifier
                .offset(y = (layoutScene.hpHeaderBackgroundOffsetY).dp)
                .fillMaxWidth(0.95f)
                .align(Alignment.TopCenter)
                .height(40.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFFFD54F))
        )
        Box(
            modifier = Modifier.padding(16.dp)
        ) {

            BattleSkyDecorations(
                sunOffsetX = layoutSky.sunOffsetX,
                sunOffsetY = layoutSky.sunOffsetY,
                cloudStartOffsetX = layoutSky.cloudStartOffsetX,
                cloudStartOffsetY = layoutSky.cloudStartOffsetY,
                cloudCenterOffsetY = layoutSky.cloudCenterOffsetY,
                cloudCenterOffsetX = layoutSky.cloudCenterOffsetX,
                sunSize = layoutSky.sunSize,
                cloudStartSize = layoutSky.cloudStartSize,
                cloudCenterSize = layoutSky.cloudCenterSize,
                onSunClick = onSunClick,
                dayPhase = dayPhase,
                onQuestClick = onQuestClick,
                onInventoryClick = onInventoryClick
            )

            BattleHpHeader(
                battleHpHeaderOffsetY = layoutScene.battleHpHeaderOffsetY,
                playerName = playerName,
                playerHp = playerHp,
                playerMaxHp = playerMaxHp,
                enemyName = enemy.name,
                enemyHp = enemyHp,
                enemyMaxHp = enemyMaxHp
            )

            BattleFeedbackTexts(
                rightBattleText = rightBattleText,
                leftBattleText = leftBattleText,
                centerBattleText = centerBattleText,
                centerBattleTextFontSize = centerBattleTextFontSize
            )

            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                BattleGround()

                BattleFighters(
                    enemy = enemy,
                    player = player,
                    playerAttacks = playerAttacks,
                    enemyAttacks = enemyAttacks,
                    rightBattleText = rightBattleText,
                    leftBattleText = leftBattleText,
                    playerOnGroundOffsetY = layoutScene.playerOnGroundOffsetY,
                    playerAttackMoveX = layoutScene.playerAttackMoveX,
                    enemyAttackMoveX = layoutScene.enemyAttackMoveX,
                    enemyOnGroundOffsetY = layoutScene.enemyOnGroundOffsetY,
                    enemyVisualOffsetY = layoutScene.enemyVisualOffsetY,
                    onEnemyClick = onEnemyClick
                )
            }
        }
    }
}

@Composable
fun BoxScope.BattleFeedbackTexts(
    rightBattleText: String?, leftBattleText: String?, centerBattleText: String?, centerBattleTextFontSize: TextUnit = 18.sp
) {
    val rightBattleTextOffset by animateDpAsState(
        targetValue = if (rightBattleText != null) (-35).dp else (-20).dp,
        label = "rightBattleTextOffset"

    )

    val leftBattleTextOffset by animateDpAsState(
        targetValue = if (leftBattleText != null) (-35).dp else (-20).dp,
        label = "leftBattleTextOffset"

    )

    val centerBattleTextOffset by animateDpAsState(
        targetValue = if (centerBattleText != null) (-45).dp else (-30).dp,
        label = "centerBattleTextOffset"

    )

    if (leftBattleText != null) {
        BattleFeedbackText(
            battleText = leftBattleText,
            alignment = Alignment.CenterStart,
            offsetY = leftBattleTextOffset
        )
    }

    if (rightBattleText != null) {
        BattleFeedbackText(
            battleText = rightBattleText,
            alignment = Alignment.CenterEnd,
            offsetY = rightBattleTextOffset
        )
    }
    if (centerBattleText != null) {
        BattleFeedbackText(
            battleText = centerBattleText,
            fontSize = centerBattleTextFontSize,
            alignment = Alignment.Center,
            offsetY = centerBattleTextOffset
        )
    }
}

@Composable
fun BoxScope.BattleSkyDecorations(
    sunOffsetX: Int,
    sunOffsetY: Int,
    dayPhase: DayPhase,
    cloudStartOffsetX: Int,
    cloudStartOffsetY: Int,
    cloudCenterOffsetY: Int,
    cloudCenterOffsetX: Int,
    sunSize: Int,
    cloudStartSize: Int,
    cloudCenterSize: Int,
    onSunClick: () -> Unit = {},
    onQuestClick: () -> Unit = {},
    onInventoryClick: () -> Unit = {}
) {
    // Sonne
    Text(
        text = if (dayPhase == DayPhase.NIGHT) "🌙" else "☀️",
        modifier = Modifier
            .align(Alignment.Center)
            .offset(x = sunOffsetX.dp, y = sunOffsetY.dp)
            .zIndex(2f)
            .clickable { onSunClick() },
        fontSize = sunSize.sp
    )

    // Wolke links
    Text(
        text = if (dayPhase == DayPhase.NIGHT) "⭐" else "☁️",
        modifier = Modifier
            .align(Alignment.TopStart)
            .offset(x = cloudStartOffsetX.dp, y = cloudStartOffsetY.dp)
            .zIndex(2f)
            .clickable { onQuestClick() },
        fontSize = cloudStartSize.sp
    )

    // Wolke mittig
    Text(
        text = if (dayPhase == DayPhase.NIGHT) "⭐" else "☁️",
        modifier = Modifier
            .align(Alignment.TopCenter)
            .offset(x = cloudCenterOffsetX.dp, y = cloudCenterOffsetY.dp)
            .zIndex(if (dayPhase == DayPhase.NIGHT) 0f else 3f),
        fontSize = cloudCenterSize.sp
    )

    // Wolke rechts
    Text(
        text = if (dayPhase == DayPhase.NIGHT) "⭐" else "☁️",
        modifier = Modifier
            .align(Alignment.TopEnd)
            .offset(x = (-cloudStartOffsetX + 10).dp, y = (cloudStartOffsetY + 10).dp)
            .zIndex(2f)
            .clickable { onInventoryClick() },
        fontSize = cloudStartSize.sp
    )
}

@Composable
fun BoxScope.BattleHpHeader(
    battleHpHeaderOffsetY: Int,
    playerName: String,
    playerHp: Int,
    playerMaxHp: Int,
    enemyName: String,
    enemyHp: Int,
    enemyMaxHp: Int
) {
    Column(
        modifier = Modifier
            .align(Alignment.TopStart)
            .offset(y = (battleHpHeaderOffsetY).dp),
        horizontalAlignment = Alignment.Start
    ) {

        Text(
            text = "$playerName HP: $playerHp/$playerMaxHp", fontSize = 14.sp
        )
        HpBar(
            currentHp = playerHp,
            maxHp = playerMaxHp,
            modifier = Modifier
                .width(120.dp)
                .height(8.dp)
        )
    }

    Column(
        modifier = Modifier
            .align(Alignment.TopEnd)
            .offset(y = (battleHpHeaderOffsetY).dp),
        horizontalAlignment = Alignment.End
    ) {

        Text(
            text = "$enemyName HP: $enemyHp/$enemyMaxHp", fontSize = 14.sp
        )
        HpBar(
            currentHp = enemyHp, maxHp = enemyMaxHp, modifier = Modifier
                .width(120.dp)
                .height(8.dp)
        )
    }
}

@Composable
fun BoxScope.BattleFighters(
    enemy: Enemy,
    player: Player,
    playerAttacks: Boolean = false,
    enemyAttacks: Boolean = false,
    rightBattleText: String?,
    leftBattleText: String?,
    playerOnGroundOffsetY: Int,
    playerAttackMoveX: Int,
    enemyOnGroundOffsetY: Int,
    enemyVisualOffsetY: Dp,
    enemyAttackMoveX: Int,
    onEnemyClick: () -> Unit = {}
) {
    val enemyWasHit = rightBattleText != null
    val playerWasHit = leftBattleText != null

    val enemyHitOffsetX by animateDpAsState(
        targetValue = if (enemyWasHit) (-8).dp else 0.dp,
        label = "enemyHitOffsetX"
    )

    val playerHitOffsetX by animateDpAsState(
        targetValue = if (playerWasHit) 8.dp else 0.dp,
        label = "playerHitOffsetX"
    )

    val playerShadowWidth by animateDpAsState(
        targetValue = if (playerAttacks || playerWasHit) 45.dp else 55.dp,
        label = "playerShadowWidth"
    )

    val enemyShadowWidth by animateDpAsState(
        targetValue = if (enemyAttacks || enemyWasHit) enemy.shadowWidth.dp else enemy.shadowWidth.dp + 10.dp,
        label = "enemyShadowWidth"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "idleOffsetY")

    val idlePlayerOffsetY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "idlePlayerOffsetY"
    )

    val idleEnemyOffsetY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "idleEnemyOffsetY"
    )


    val playerOffsetX by animateDpAsState(
        targetValue = if (playerAttacks) playerAttackMoveX.dp else 0.dp,
        label = "playerAttackOffset"
    )

    val enemyOffsetX by animateDpAsState(
        targetValue = if (enemyAttacks) -enemyAttackMoveX.dp else 0.dp, label = "enemyAttackOffset"
    )
    //Schatten Spieler
    Box(
        modifier = Modifier
            .align(Alignment.CenterStart)
            .offset(x = playerOffsetX + 20.dp)
            .offset(y = (playerOnGroundOffsetY + 35).dp)
            .width(playerShadowWidth)
            .height(10.dp)
            .clip(RoundedCornerShape(percent = 50))
            .background(Color.Black.copy(alpha = 0.25f))
    )
    Image(
        painter = painterResource(playerImageRes(player)),
        contentDescription = "Felix",
        modifier = Modifier
            .align(Alignment.CenterStart)
            .offset(x = playerOffsetX + playerHitOffsetX-40.dp)
            .offset(y = playerOnGroundOffsetY.dp + idlePlayerOffsetY.dp - 30.dp)
            .size(200.dp)
            .graphicsLayer {
                scaleX = if (playerAttacks) 1.2f else 1f
                scaleY = if (playerAttacks) 1.2f else 1f
            },
        contentScale = ContentScale.Fit
    )

    //Schatten Gegner
    Box(
        modifier = Modifier
            .align(Alignment.CenterEnd)
            .offset(x = enemyOffsetX + enemyHitOffsetX)
            .offset(y = (enemyOnGroundOffsetY + 35).dp)
            .width(enemyShadowWidth)
            .height(10.dp)
            .clip(RoundedCornerShape(percent = 50))
            .background(Color.Black.copy(alpha = 0.25f))
    )

    Image(
        painter = painterResource(enemyImageRes(enemy.name)),
        contentDescription = enemy.name,
        modifier = Modifier
            .align(Alignment.CenterEnd)
            .offset(x = enemyOffsetX + enemyHitOffsetX+110.dp)
            .offset(y = enemyOnGroundOffsetY.dp + idleEnemyOffsetY.dp + enemyVisualOffsetY-30.dp)
            .size(300.dp)
            .graphicsLayer {
                scaleX = if (enemyAttacks) 1.2f else 1f
                scaleY = if (enemyAttacks) 1.2f else 1f
            }
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                onEnemyClick()
            }
    )
}

@Composable
fun BoxScope.BattleGround() {
    //Gras
    Box(
        modifier = Modifier
            .offset(y = (-32).dp)
            .align(Alignment.BottomCenter)
            .fillMaxWidth(0.92f)
            .height(10.dp)
            .clip(RoundedCornerShape(50))
            .background(Color(0xFF43A047))

    )

    // Erde
    Box(
        modifier = Modifier
            .offset(y = (-10).dp)
            .align(Alignment.BottomCenter)
            .fillMaxWidth(0.92f)
            .height(28.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFF5D4037))
    )
}

@Composable
fun BoxScope.BattleFeedbackText(
    battleText: String,
    fontSize: TextUnit = 18.sp,
    alignment: Alignment,
    offsetY: Dp,
) {

    Text(
        text = battleText,
        modifier = Modifier
            .align(alignment)
            .offset(y = offsetY)
            .zIndex(3f)
            .background(Color.Black.copy(alpha = 0.45f), RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        color = if (battleText.contains("KRIT") || battleText.contains("Tod")) Color.Red else Color.White,
        fontSize = fontSize,
        fontWeight = FontWeight.Bold
    )

}

@DrawableRes
fun playerImageRes(player: Player): Int {
    val weaponName = player.equippedWeapon?.name
        ?.replace(Regex("""\s+[IVXLCDM]+$"""), "")

    return when (player.equippedArmor?.name to weaponName) {
        ItemNamen.DIAMANTEN_RÜSTUNG to ItemNamen.DIAMANTENSCHWERT -> R.drawable.felix_dr_ds
        ItemNamen.DIAMANTEN_RÜSTUNG to ItemNamen.EISENSCHWERT -> R.drawable.felix_dr_es
        ItemNamen.DIAMANTEN_RÜSTUNG to ItemNamen.GOLDENESSCHWERT -> R.drawable.felix_dr_gs
        ItemNamen.DIAMANTEN_RÜSTUNG to ItemNamen.HOLZSCHWERT -> R.drawable.felix_dr_hs
        ItemNamen.DIAMANTEN_RÜSTUNG to ItemNamen.SILBERSCHWERT -> R.drawable.felix_dr_ss

        ItemNamen.EINFACHE_RÜSTUNG to ItemNamen.DIAMANTENSCHWERT -> R.drawable.felix_er_ds
        ItemNamen.EINFACHE_RÜSTUNG to ItemNamen.EISENSCHWERT -> R.drawable.felix_er_es
        ItemNamen.EINFACHE_RÜSTUNG to ItemNamen.GOLDENESSCHWERT -> R.drawable.felix_er_gs
        ItemNamen.EINFACHE_RÜSTUNG to ItemNamen.HOLZSCHWERT -> R.drawable.felix_er_hs
        ItemNamen.EINFACHE_RÜSTUNG to ItemNamen.SILBERSCHWERT -> R.drawable.felix_er_ss

        ItemNamen.GOLD_RÜSTUNG to ItemNamen.DIAMANTENSCHWERT -> R.drawable.felix_gr_ds
        ItemNamen.GOLD_RÜSTUNG to ItemNamen.EISENSCHWERT -> R.drawable.felix_gr_es
        ItemNamen.GOLD_RÜSTUNG to ItemNamen.GOLDENESSCHWERT -> R.drawable.felix_gr_gs
        ItemNamen.GOLD_RÜSTUNG to ItemNamen.HOLZSCHWERT -> R.drawable.felix_gr_hs
        ItemNamen.GOLD_RÜSTUNG to ItemNamen.SILBERSCHWERT -> R.drawable.felix_gr_ss

        ItemNamen.EISEN_RÜSTUNG to ItemNamen.DIAMANTENSCHWERT -> R.drawable.felix_ir_ds
        ItemNamen.EISEN_RÜSTUNG to ItemNamen.EISENSCHWERT -> R.drawable.felix_ir_es
        ItemNamen.EISEN_RÜSTUNG to ItemNamen.GOLDENESSCHWERT -> R.drawable.felix_ir_gs
        ItemNamen.EISEN_RÜSTUNG to ItemNamen.HOLZSCHWERT -> R.drawable.felix_ir_hs
        ItemNamen.EISEN_RÜSTUNG to ItemNamen.SILBERSCHWERT -> R.drawable.felix_ir_ss

        ItemNamen.SILBER_RÜSTUNG to ItemNamen.DIAMANTENSCHWERT -> R.drawable.felix_sr_ds
        ItemNamen.SILBER_RÜSTUNG to ItemNamen.EISENSCHWERT -> R.drawable.felix_sr_es
        ItemNamen.SILBER_RÜSTUNG to ItemNamen.GOLDENESSCHWERT -> R.drawable.felix_sr_gs
        ItemNamen.SILBER_RÜSTUNG to ItemNamen.HOLZSCHWERT -> R.drawable.felix_sr_hs
        ItemNamen.SILBER_RÜSTUNG to ItemNamen.SILBERSCHWERT -> R.drawable.felix_sr_ss
        ItemNamen.DIAMANTEN_RÜSTUNG to null -> R.drawable.felix_dr_staff
        ItemNamen.EINFACHE_RÜSTUNG to null -> R.drawable.felix_er_staff
        ItemNamen.GOLD_RÜSTUNG to null -> R.drawable.felix_gr_staff
        ItemNamen.EISEN_RÜSTUNG to null -> R.drawable.felix_ir_staff
        ItemNamen.SILBER_RÜSTUNG to null -> R.drawable.felix_sr_staff

        null to ItemNamen.GOBLIN_SCHWERT -> R.drawable.felix_none_goblin_sword
        null to ItemNamen.WOLF_SCHWERT -> R.drawable.felix_none_wolf_slayer
        null to ItemNamen.STIER_SCHWERT -> R.drawable.felix_none_bull_breaker
        null to ItemNamen.HOLZSCHWERT -> R.drawable.felix_none_hs
        null to ItemNamen.EISENSCHWERT -> R.drawable.felix_none_es
        null to ItemNamen.SILBERSCHWERT -> R.drawable.felix_none_ss
        null to ItemNamen.GOLDENESSCHWERT -> R.drawable.felix_none_gs
        null to ItemNamen.DIAMANTENSCHWERT -> R.drawable.felix_none_ds
        ItemNamen.DIAMANTEN_RÜSTUNG to ItemNamen.GOBLIN_SCHWERT -> R.drawable.felix_dr_goblin_sword
        ItemNamen.DIAMANTEN_RÜSTUNG to ItemNamen.WOLF_SCHWERT -> R.drawable.felix_dr_wolf_slayer
        ItemNamen.DIAMANTEN_RÜSTUNG to ItemNamen.STIER_SCHWERT -> R.drawable.felix_dr_bull_breaker

        ItemNamen.EINFACHE_RÜSTUNG to ItemNamen.GOBLIN_SCHWERT -> R.drawable.felix_er_goblin_sword
        ItemNamen.EINFACHE_RÜSTUNG to ItemNamen.WOLF_SCHWERT -> R.drawable.felix_er_wolf_slayer
        ItemNamen.EINFACHE_RÜSTUNG to ItemNamen.STIER_SCHWERT -> R.drawable.felix_er_bull_breaker

        ItemNamen.GOLD_RÜSTUNG to ItemNamen.GOBLIN_SCHWERT -> R.drawable.felix_gr_goblin_sword
        ItemNamen.GOLD_RÜSTUNG to ItemNamen.WOLF_SCHWERT -> R.drawable.felix_gr_wolf_slayer
        ItemNamen.GOLD_RÜSTUNG to ItemNamen.STIER_SCHWERT -> R.drawable.felix_gr_bull_breaker

        ItemNamen.EISEN_RÜSTUNG to ItemNamen.GOBLIN_SCHWERT -> R.drawable.felix_ir_goblin_sword
        ItemNamen.EISEN_RÜSTUNG to ItemNamen.WOLF_SCHWERT -> R.drawable.felix_ir_wolf_slayer
        ItemNamen.EISEN_RÜSTUNG to ItemNamen.STIER_SCHWERT -> R.drawable.felix_ir_bull_breaker

        ItemNamen.SILBER_RÜSTUNG to ItemNamen.GOBLIN_SCHWERT -> R.drawable.felix_sr_goblin_sword
        ItemNamen.SILBER_RÜSTUNG to ItemNamen.WOLF_SCHWERT -> R.drawable.felix_sr_wolf_slayer
        ItemNamen.SILBER_RÜSTUNG to ItemNamen.STIER_SCHWERT -> R.drawable.felix_sr_bull_breaker

        else -> R.drawable.felix_pixel_art
    }
}

@DrawableRes
fun enemyImageRes(enemyName: String): Int =
    when (enemyName) {
        "Goblin" -> R.drawable.enemy_goblin
        "Geist" -> R.drawable.enemy_geist
        "Skelett" -> R.drawable.enemy_skelett
        "Wolf" -> R.drawable.enemy_wolf
        "Ork" -> R.drawable.enemy_ork
        "Troll" -> R.drawable.enemy_troll
        "Stier" -> R.drawable.enemy_stier
        "Drache" -> R.drawable.enemy_drache
        "Hexe" -> R.drawable.enemy_hexe
        else -> R.drawable.enemy_goblin
    }


@Preview(
    name = "Battle Scene", showBackground = true
)
@Composable
fun BattleScenePreview1() {
    BattleScene(
        layoutScene = BattleSceneLayout(
            enemyOnGroundOffsetY = 17,
            playerOnGroundOffsetY = 17
        ),
        layoutSky = BattleSkyLayout(),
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
