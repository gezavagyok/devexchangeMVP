package com.example.devexchangemvp.model.command

import com.example.devexchangemvp.model.selection.Selection

class ClearCommand(
    private val accumulatorSel: Selection<Double>,
    private val operandSel: Selection<Double>
) : Command {
    override fun execute() {
        accumulatorSel.set(0.0)
        operandSel.set(0.0)
        println("Clear command executed! [acc: ${accumulatorSel.get()}, op: ${operandSel.get()}]")
    }
}