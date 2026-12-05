package com.ouazzaniapps.felixquest.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue

@Composable
fun HpBar(
    currentHp: Int,
    maxHp: Int,
    modifier: Modifier = Modifier

) {
    val progress = (currentHp.toFloat() / maxHp).coerceIn(0f, 1f)
    val animatedHealFraction by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 350, easing = FastOutSlowInEasing),
        label = "hpBarAnimation"
    )

    val barColor = when {
        progress > 0.5f -> Color.Green
        progress > 0.25f -> Color.Yellow
        else -> Color.Red
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color.LightGray)
            .border(2.dp, Color.Black, RoundedCornerShape(12.dp))

    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(animatedHealFraction)
                .fillMaxSize()
                .background(barColor)

        )
    }
}



