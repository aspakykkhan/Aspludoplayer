package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.DiceState
import com.example.model.LudoState
import com.example.model.Token
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

class LudoViewModel : ViewModel() {
    private val _state = MutableStateFlow(LudoState())
    val state: StateFlow<LudoState> = _state.asStateFlow()

    // Indexes on the main 52-step path where tokens start
    // 0=Red(Bottom), 1=Green(Right), 2=Yellow(Top), 3=Blue(Left)
    private val startIndexes = listOf(39, 26, 13, 0)
    // Indexes on the main path which are safe spots
    private val safeSpots = listOf(0, 8, 13, 21, 26, 34, 39, 47)
    
    private val playerNames = listOf("Red", "Green", "Yellow", "Blue")

    fun rollDice() {
        if (_state.value.diceState != DiceState.WAIT_TO_ROLL) return
        
        viewModelScope.launch {
            _state.update { it.copy(diceState = DiceState.ROLLING) }
            for (i in 1..10) {
                _state.update { it.copy(diceValue = Random.nextInt(1, 7)) }
                delay(50)
            }
            
            val value = Random.nextInt(1, 7)
            _state.update { it.copy(diceValue = value) }

            val movableTokens = _state.value.tokens.filter { it.playerId == _state.value.currentPlayer && canMove(it, value) }
            
            if (movableTokens.isEmpty()) {
                // Cannot move any token, pass turn
                passTurn()
            } else if (movableTokens.size == 1 && movableTokens.first().steps > 0 && movableTokens.first().steps + value <= 57) {
                // Auto complete if only one move, but to be safer with UI feedback, wait for user.
                _state.update { it.copy(diceState = DiceState.WAIT_TO_MOVE, message = "${playerNames[it.currentPlayer]} rolled $value. Select a token.") }
            } else {
                _state.update { it.copy(diceState = DiceState.WAIT_TO_MOVE, message = "${playerNames[it.currentPlayer]} rolled $value. Select a token.") }
            }
        }
    }

    private fun canMove(token: Token, diceVal: Int): Boolean {
        if (token.steps == 0) {
            return diceVal == 6
        }
        return token.steps + diceVal <= 57
    }

    fun moveToken(token: Token) {
        val currentState = _state.value
        if (currentState.diceState != DiceState.WAIT_TO_MOVE) return
        if (token.playerId != currentState.currentPlayer) return
        val diceVal = currentState.diceValue
        if (!canMove(token, diceVal)) return

        viewModelScope.launch {
            // Disable interactions during move
            _state.update { it.copy(diceState = DiceState.MOVING_TOKEN) }
            
            var currentSteps = token.steps
            val targetSteps = if (currentSteps == 0 && diceVal == 6) 1 else currentSteps + diceVal
            
            var killedOpponent = false
            
            // Increment steps one by one
            while (currentSteps < targetSteps) {
                // If entering the board, jump directly to 1
                if (currentSteps == 0 && targetSteps == 1) {
                    currentSteps = 1
                } else {
                    currentSteps++
                }
                
                val updatedTokens = _state.value.tokens.toMutableList()
                val tokenIndex = updatedTokens.indexOfFirst { it.playerId == token.playerId && it.id == token.id }
                if (tokenIndex != -1) {
                    updatedTokens[tokenIndex] = token.copy(steps = currentSteps)
                    _state.update { it.copy(tokens = updatedTokens) }
                    delay(200) // Delay between steps
                }
            }
            
            val updatedTokens = _state.value.tokens.toMutableList()
            val tokenIndex = updatedTokens.indexOfFirst { it.playerId == token.playerId && it.id == token.id }
            val finalToken = updatedTokens[tokenIndex]
            
            if (finalToken.steps in 1..51) {
                val physicalIndex = (startIndexes[token.playerId] + finalToken.steps - 1) % 52
                // Check collisions
                if (physicalIndex !in safeSpots) {
                    updatedTokens.forEachIndexed { idx, otherToken ->
                        if (otherToken.playerId != token.playerId && otherToken.steps in 1..51) {
                            val otherPhysicalStr = (startIndexes[otherToken.playerId] + otherToken.steps - 1) % 52
                            if (physicalIndex == otherPhysicalStr) {
                                // Kill!
                                updatedTokens[idx] = otherToken.copy(steps = 0)
                                killedOpponent = true
                            }
                        }
                    }
                }
            }
            
            // Winner check
            val winners = _state.value.winners.toMutableList()
            if (updatedTokens.count { it.playerId == token.playerId && it.steps == 57 } == 4) {
                if (!winners.contains(token.playerId)) {
                    winners.add(token.playerId)
                }
            }
            
            _state.update { it.copy(tokens = updatedTokens, winners = winners) }
            
            if (targetSteps == 57 || killedOpponent || diceVal == 6) {
                // Get another turn
                if (winners.contains(_state.value.currentPlayer)) {
                    passTurn()
                } else {
                    _state.update { it.copy(diceState = DiceState.WAIT_TO_ROLL, message = "${playerNames[it.currentPlayer]} rolled a 6 or scored! Roll again.") }
                }
            } else {
                passTurn()
            }
        }
    }

    private fun passTurn() {
        var nPlayer = _state.value.currentPlayer
        val winnersList = _state.value.winners
        if (winnersList.size >= 3) {
            _state.update { it.copy(message = "Game Over!", diceState = DiceState.WAIT_TO_ROLL) }
            return
        }
        
        do {
            nPlayer = (nPlayer + 1) % 4
        } while (winnersList.contains(nPlayer))
        
        _state.update { it.copy(
            currentPlayer = nPlayer, 
            diceState = DiceState.WAIT_TO_ROLL,
            message = "${playerNames[nPlayer]}'s Turn"
        )}
    }
}
