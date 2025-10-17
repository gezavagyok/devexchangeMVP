package com.example.devexchangemvp.model

/**
 * operand   operator   operand    result
 *    1         +          1     =   2
 *
 * The first operand will be used as accumulator, so the calculations can be chained.
 *
 * CalculatorModel store 2 numbers, and an operation to clear them.
 */
interface CalculatorModel {
    fun getAccumulator(): Double
    fun getCurrentOperand(): Double
    fun setAccumulator(value: Double)
    fun setCurrentOperand(value: Double)
    fun clear()
}