package com.example.devexchangemvp.model.command

import com.example.devexchangemvp.model.selection.Selection

class SubtractCommand(
    val accumulatorSel: Selection<Double>,
    val operandSel: Selection<Double>
) : Command {

    override fun execute() {
        val a = accumulatorSel.get()
        val b = operandSel.get()
        accumulatorSel.set(a - b)
        operandSel.set(0.0)
        println("Subtract command executed! [acc: ${accumulatorSel.get()}, op: ${operandSel.get()}]")
    }
}