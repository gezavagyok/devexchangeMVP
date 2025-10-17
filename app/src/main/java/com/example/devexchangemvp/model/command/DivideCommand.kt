package com.example.devexchangemvp.model.command

import com.example.devexchangemvp.model.selection.Selection

class DivideCommand(
    private val accumulatorSel: Selection<Double>,
    private val operandSel: Selection<Double>
): Command {
    override fun execute() {
        val a = accumulatorSel.get()
        val b = operandSel.get()
        if (b == 0.0) {
            // todo: error handling
            println("Error: Division by 0.")
            return
        }
        accumulatorSel.set(a / b)
        operandSel.set(0.0)
        println("Divide command executed! [acc: ${accumulatorSel.get()}, op: ${operandSel.get()}]")
    }
}