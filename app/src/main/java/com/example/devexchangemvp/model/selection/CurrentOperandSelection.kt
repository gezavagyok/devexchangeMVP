package com.example.devexchangemvp.model.selection

import com.example.devexchangemvp.model.CalculatorModel

class CurrentOperandSelection(private val model: CalculatorModel) : Selection<Double> {
    override fun get(): Double = model.getCurrentOperand()
    override fun set(value: Double) {
        model.setCurrentOperand(value)
    }
}