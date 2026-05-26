package com.example.model

data class Token(
    val id: Int,
    val playerId: Int,
    val steps: Int = 0 // 0 = Yard, 1..51 = Main Track, 52..56 = Home Track, 57 = Finished
)

enum class DiceState {
    WAIT_TO_ROLL,
    ROLLING,
    WAIT_TO_MOVE,
    MOVING_TOKEN
}

data class LudoState(
    val tokens: List<Token> = List(16) { Token(it % 4, it / 4) },
    val currentPlayer: Int = 0,
    val diceValue: Int = 1,
    val diceState: DiceState = DiceState.WAIT_TO_ROLL,
    val message: String = "Red's Turn",
    val winners: List<Int> = emptyList()
)
