package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import android.view.SoundEffectConstants
import com.example.model.DiceState
import com.example.model.Token
import com.example.viewmodel.LudoViewModel

val colorRed = Color(0xFFE53935)
val colorGreen = Color(0xFF43A047)
val colorYellow = Color(0xFFFFB300)
val colorBlue = Color(0xFF1E88E5)
val colors = listOf(colorRed, colorGreen, colorYellow, colorBlue)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(onBack: () -> Unit) {
    val viewModel: LudoViewModel = viewModel()
    val state by viewModel.state.collectAsState()
    val view = LocalView.current

    LaunchedEffect(state.diceValue, state.diceState) {
        if (state.diceState == DiceState.ROLLING) {
            view.playSoundEffect(SoundEffectConstants.CLICK)
        }
    }
    
    LaunchedEffect(state.currentPlayer) {
        view.playSoundEffect(SoundEffectConstants.NAVIGATION_UP)
    }

    val totalSteps = remember(state.tokens) { state.tokens.sumOf { it.steps } }

    LaunchedEffect(totalSteps) {
        if (state.diceState == DiceState.MOVING_TOKEN) {
            view.playSoundEffect(SoundEffectConstants.CLICK)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ludo Master") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF5F5F7)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            
            // Player Turn Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(100),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(8.dp).fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(colors[state.currentPlayer], CircleShape)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = state.message,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.DarkGray
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .padding(16.dp)
                    .shadow(8.dp, RoundedCornerShape(12.dp))
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
            ) {
                LudoBoardCanvas(state.tokens) { clickedToken ->
                    viewModel.moveToken(clickedToken)
                }
            }

            Spacer(modifier = Modifier.weight(1f))
            
            // Dice Control
            Card(
                modifier = Modifier
                    .size(100.dp)
                    .padding(bottom = 16.dp)
                    .clickable(enabled = state.diceState == DiceState.WAIT_TO_ROLL) {
                        viewModel.rollDice()
                    },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (state.diceState == DiceState.WAIT_TO_ROLL) colors[state.currentPlayer] else Color.Gray
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    if (state.diceState == DiceState.WAIT_TO_ROLL) {
                        Text(
                            text = "ROLL",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    } else {
                        DiceFace(value = state.diceValue)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

val mainPath = listOf(
    Pair(1,6), Pair(2,6), Pair(3,6), Pair(4,6), Pair(5,6), // 0..4 (Left arm top)
    Pair(6,5), Pair(6,4), Pair(6,3), Pair(6,2), Pair(6,1), Pair(6,0), // 5..10 (Top arm left)
    Pair(7,0), Pair(8,0), // 11..12 (Top cap)
    Pair(8,1), Pair(8,2), Pair(8,3), Pair(8,4), Pair(8,5), // 13..17 (Top arm right)
    Pair(9,6), Pair(10,6), Pair(11,6), Pair(12,6), Pair(13,6), Pair(14,6), // 18..23 (Right arm top)
    Pair(14,7), Pair(14,8), // 24..25 (Right cap)
    Pair(13,8), Pair(12,8), Pair(11,8), Pair(10,8), Pair(9,8), // 26..30 (Right arm bottom)
    Pair(8,9), Pair(8,10), Pair(8,11), Pair(8,12), Pair(8,13), Pair(8,14), // 31..36 (Bottom arm right)
    Pair(7,14), Pair(6,14), // 37..38 (Bottom cap)
    Pair(6,13), Pair(6,12), Pair(6,11), Pair(6,10), Pair(6,9), // 39..43 (Bottom arm left)
    Pair(5,8), Pair(4,8), Pair(3,8), Pair(2,8), Pair(1,8), Pair(0,8), // 44..49 (Left arm bottom)
    Pair(0,7), Pair(0,6) // 50..51 (Left cap)
)

val homePaths = listOf(
    // 0: Red (Bottom arm going up)
    listOf(Pair(7,13), Pair(7,12), Pair(7,11), Pair(7,10), Pair(7,9)),
    // 1: Green (Right arm going left)
    listOf(Pair(13,7), Pair(12,7), Pair(11,7), Pair(10,7), Pair(9,7)),
    // 2: Yellow (Top arm going down)
    listOf(Pair(7,1), Pair(7,2), Pair(7,3), Pair(7,4), Pair(7,5)),
    // 3: Blue (Left arm going right)
    listOf(Pair(1,7), Pair(2,7), Pair(3,7), Pair(4,7), Pair(5,7))
)

val yardOffsets = listOf(
    // 0: Red (Bottom-Left)
    listOf(Pair(1.5f, 10.5f), Pair(3.5f, 10.5f), Pair(1.5f, 12.5f), Pair(3.5f, 12.5f)),
    // 1: Green (Bottom-Right)
    listOf(Pair(10.5f, 10.5f), Pair(12.5f, 10.5f), Pair(10.5f, 12.5f), Pair(12.5f, 12.5f)),
    // 2: Yellow (Top-Right)
    listOf(Pair(10.5f, 1.5f), Pair(12.5f, 1.5f), Pair(10.5f, 3.5f), Pair(12.5f, 3.5f)),
    // 3: Blue (Top-Left)
    listOf(Pair(1.5f, 1.5f), Pair(3.5f, 1.5f), Pair(1.5f, 3.5f), Pair(3.5f, 3.5f))
)

@Composable
fun LudoBoardCanvas(tokens: List<Token>, onTokenClick: (Token) -> Unit) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val widthPx = constraints.maxWidth.toFloat()
        val cellSize = widthPx / 15f
        val density = LocalDensity.current

        Canvas(modifier = Modifier.fillMaxSize()) {
            // Draw bases
            drawRect(colorBlue, topLeft = Offset(0f, 0f), size = Size(cellSize*6, cellSize*6)) // Top-Left
            drawRect(colorYellow, topLeft = Offset(cellSize*9, 0f), size = Size(cellSize*6, cellSize*6)) // Top-Right
            drawRect(colorRed, topLeft = Offset(0f, cellSize*9), size = Size(cellSize*6, cellSize*6)) // Bottom-Left
            drawRect(colorGreen, topLeft = Offset(cellSize*9, cellSize*9), size = Size(cellSize*6, cellSize*6)) // Bottom-Right
            
            // Draw white yards
            drawRect(Color.White, topLeft = Offset(cellSize*1, cellSize*1), size = Size(cellSize*4, cellSize*4))
            drawRect(Color.White, topLeft = Offset(cellSize*10, cellSize*1), size = Size(cellSize*4, cellSize*4))
            drawRect(Color.White, topLeft = Offset(cellSize*1, cellSize*10), size = Size(cellSize*4, cellSize*4))
            drawRect(Color.White, topLeft = Offset(cellSize*10, cellSize*10), size = Size(cellSize*4, cellSize*4))

            // Draw Paths
            mainPath.forEach { (x, y) ->
                drawRect(Color.White, topLeft = Offset(x * cellSize, y * cellSize), size = Size(cellSize, cellSize))
                drawRect(Color.LightGray, topLeft = Offset(x * cellSize, y * cellSize), size = Size(cellSize, cellSize), style = Stroke(width = 2f))
            }

            // Draw Home Paths
            homePaths.forEachIndexed { i, path ->
                path.forEach { (x, y) ->
                    drawRect(colors[i], topLeft = Offset(x * cellSize, y * cellSize), size = Size(cellSize, cellSize))
                    drawRect(Color.LightGray, topLeft = Offset(x * cellSize, y * cellSize), size = Size(cellSize, cellSize), style = Stroke(width = 2f))
                }
            }

            // Center Cross
            val centerPath = androidx.compose.ui.graphics.Path().apply {
                moveTo(cellSize*6, cellSize*6)
                lineTo(cellSize*9, cellSize*6)
                lineTo(cellSize*7.5f, cellSize*7.5f)
                close()
            }
            drawPath(centerPath, colorYellow)
            
            val centerPath2 = androidx.compose.ui.graphics.Path().apply {
                moveTo(cellSize*9, cellSize*6)
                lineTo(cellSize*9, cellSize*9)
                lineTo(cellSize*7.5f, cellSize*7.5f)
                close()
            }
            drawPath(centerPath2, colorGreen)
            
            val centerPath3 = androidx.compose.ui.graphics.Path().apply {
                moveTo(cellSize*6, cellSize*9)
                lineTo(cellSize*9, cellSize*9)
                lineTo(cellSize*7.5f, cellSize*7.5f)
                close()
            }
            drawPath(centerPath3, colorRed)
            
            val centerPath4 = androidx.compose.ui.graphics.Path().apply {
                moveTo(cellSize*6, cellSize*6)
                lineTo(cellSize*6, cellSize*9)
                lineTo(cellSize*7.5f, cellSize*7.5f)
                close()
            }
            drawPath(centerPath4, colorBlue)
            
            // Safe spots (colored)
            val startIndices = listOf(39, 26, 13, 0)
            startIndices.forEachIndexed { i, idx ->
                val (x,y) = mainPath[idx]
                drawRect(colors[i], topLeft = Offset(x * cellSize, y * cellSize), size = Size(cellSize, cellSize))
            }
        }
        
        // Star Icons for safe spots
        val starSpots = listOf(8, 21, 34, 47)
        starSpots.forEach {
            val (x,y) = mainPath[it]
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = "Safe Zone",
                tint = Color.LightGray.copy(alpha = 0.8f),
                modifier = Modifier
                    .offset(
                        x = with(density) { (x * cellSize + cellSize * 0.15f).toDp() },
                        y = with(density) { (y * cellSize + cellSize * 0.15f).toDp() }
                    )
                    .size(with(density) { (cellSize * 0.7f).toDp() })
            )
        }
        
        // Tokens as Composables
        val startIndexes = listOf(39, 26, 13, 0)
        tokens.forEach { token ->
            var tx = 0f
            var ty = 0f
            if (token.steps == 0) {
                // Yard
                tx = yardOffsets[token.playerId][token.id].first * cellSize
                ty = yardOffsets[token.playerId][token.id].second * cellSize
            } else if (token.steps in 1..51) {
                val idx = (startIndexes[token.playerId] + token.steps - 1) % 52
                tx = mainPath[idx].first * cellSize + cellSize / 2f
                ty = mainPath[idx].second * cellSize + cellSize / 2f
            } else if (token.steps in 52..56) {
                val idx = token.steps - 52
                tx = homePaths[token.playerId][idx].first * cellSize + cellSize / 2f
                ty = homePaths[token.playerId][idx].second * cellSize + cellSize / 2f
            } else {
                // Center
                tx = 7.5f * cellSize
                ty = 7.5f * cellSize
            }
            
            // Handle overlapping tokens
            val overlappingTokens = tokens.filter { it.playerId == token.playerId && it.steps == token.steps && it.id < token.id }
            tx += overlappingTokens.size * 5f
            ty -= overlappingTokens.size * 5f
            
            val animatedX by androidx.compose.animation.core.animateDpAsState(
                targetValue = with(density) { (tx - cellSize * 0.35f).toDp() }, 
                animationSpec = androidx.compose.animation.core.tween(durationMillis = 200, easing = androidx.compose.animation.core.LinearEasing)
            )
            val animatedY by androidx.compose.animation.core.animateDpAsState(
                targetValue = with(density) { (ty - cellSize * 0.35f).toDp() }, 
                animationSpec = androidx.compose.animation.core.tween(durationMillis = 200, easing = androidx.compose.animation.core.LinearEasing)
            )
            
            with(density) {
                Box(
                    modifier = Modifier
                        .offset(x = animatedX, y = animatedY)
                        .size((cellSize * 0.7f).toDp())
                        .background(Color.White, CircleShape)
                        .padding(2.dp)
                        .background(colors[token.playerId], CircleShape)
                        .clickable { onTokenClick(token) }
                )
            }
        }
    }
}

@Composable
fun DiceFace(value: Int) {
    Box(
        modifier = Modifier.fillMaxSize().padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        val dotModifier = Modifier
            .size(14.dp)
            .background(Color.White, CircleShape)
            
        Box(modifier = Modifier.fillMaxSize().padding(12.dp)) {
            if (value in listOf(1, 3, 5)) {
                Box(modifier = dotModifier.align(Alignment.Center))
            }
            if (value in 2..6) {
                Box(modifier = dotModifier.align(Alignment.TopStart))
                Box(modifier = dotModifier.align(Alignment.BottomEnd))
            }
            if (value in 4..6) {
                Box(modifier = dotModifier.align(Alignment.TopEnd))
                Box(modifier = dotModifier.align(Alignment.BottomStart))
            }
            if (value == 6) {
                Box(modifier = dotModifier.align(Alignment.CenterStart))
                Box(modifier = dotModifier.align(Alignment.CenterEnd))
            }
        }
    }
}
