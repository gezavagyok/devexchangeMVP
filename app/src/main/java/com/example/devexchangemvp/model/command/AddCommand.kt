package com.example.devexchangemvp.model.command

import com.example.devexchangemvp.model.selection.Selection

class AddCommand(
    private val accumulatorSel: Selection<Double>,
    private val operandSel: Selection<Double>
) : Command {
    override fun execute() {
        val a = accumulatorSel.get()
        val b = operandSel.get()
        accumulatorSel.set(a + b)
        operandSel.set(0.0)
        println("Add command executed! [acc: ${accumulatorSel.get()}, op: ${operandSel.get()}]")
    }
}