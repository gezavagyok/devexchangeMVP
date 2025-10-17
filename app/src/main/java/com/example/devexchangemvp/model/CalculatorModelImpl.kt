package com.example.devexchangemvp.model

class CalculatorModelImpl : CalculatorModel {
    private var accumulator: Double = 0.0
    private var currentOperand: Double = 0.0

    override fun getAccumulator(): Double = accumulator
    override fun getCurrentOperand(): Double = currentOperand

    override fun setAccumulator(value: Double) {
        accumulator = value
    }

    override fun setCurrentOperand(value: Double) {
        currentOperand = value
    }

    override fun clear() {
        accumulator = 0.0
        currentOperand = 0.0
    }
}