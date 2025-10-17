package com.example.devexchangemvp.presenter

import com.example.devexchangemvp.model.Operator

/**
 * Interactor captures user events, which map to selections and commands.
 * In Android, the “View” (e.g. button clicks) can delegate to an Interactor.
 */
interface Interactor {
    fun onDigitPressed(digit: Int)
    fun onOperatorPressed(op: Operator)
    fun onClearPressed()
    fun onEqualsPressed()
}