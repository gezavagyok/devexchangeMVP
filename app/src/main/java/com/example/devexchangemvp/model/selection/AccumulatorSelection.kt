package com.example.devexchangemvp.model.selection

import com.example.devexchangemvp.model.CalculatorModel

class AccumulatorSelection(private val model: CalculatorModel) : Selection<Double> {
    override fun get(): Double = model.getAccumulator()
    override fun set(value: Double) {
        model.setAccumulator(value)
    }
}