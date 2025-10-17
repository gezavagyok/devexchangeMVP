package com.example.devexchangemvp.view

import com.example.devexchangemvp.presenter.CalculatorPresenter

/**
 * Minimal view interface that presenter will use to update UI and receive user input.
 */
interface CalculatorView {
    fun showCurrentOperand(value: Double)
    fun showAccumulator(value: Double)
    fun setPresenter(presenter: CalculatorPresenter)
}