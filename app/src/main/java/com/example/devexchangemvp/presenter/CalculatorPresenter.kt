package com.example.devexchangemvp.presenter

import com.example.devexchangemvp.model.CalculatorModel
import com.example.devexchangemvp.model.Operator
import com.example.devexchangemvp.model.command.AddCommand
import com.example.devexchangemvp.model.command.ClearCommand
import com.example.devexchangemvp.model.command.Command
import com.example.devexchangemvp.model.command.DivideCommand
import com.example.devexchangemvp.model.command.MultiplyCommand
import com.example.devexchangemvp.model.command.SubtractCommand
import com.example.devexchangemvp.model.selection.AccumulatorSelection
import com.example.devexchangemvp.model.selection.CurrentOperandSelection
import com.example.devexchangemvp.view.CalculatorView

class CalculatorPresenter(
    private val model: CalculatorModel,
    private val view: CalculatorView
) : Interactor {

    private val accumulatorSel = AccumulatorSelection(model)
    private val operandSel = CurrentOperandSelection(model)

    private var pendingCommand: Command? = null

    init {
        // initialize view
        view.setPresenter(this)
        view.showAccumulator(accumulatorSel.get())
        view.showCurrentOperand(operandSel.get())
    }

    // todo: decimal support
    override fun onDigitPressed(digit: Int) {
        println("onDigitPressed($digit)")
        val cur = operandSel.get()
        val new = cur * 10 + digit
        operandSel.set(new)
        view.showCurrentOperand(new)
    }

    override fun onOperatorPressed(op: Operator) {
        println("onOperatorPressed($op)")

        pendingCommand = when (op) {
            Operator.ADD -> AddCommand(accumulatorSel, operandSel)
            Operator.SUBTRACT -> SubtractCommand(accumulatorSel, operandSel)
            Operator.MULTIPLY -> MultiplyCommand(accumulatorSel, operandSel)
            Operator.DIVIDE -> DivideCommand(accumulatorSel, operandSel)
        }

        view.showCurrentOperand(accumulatorSel.get())

        accumulatorSel.set(operandSel.get())
        operandSel.set(0.0)
    }

    override fun onEqualsPressed() {
        println("onEqualsPressed()")
        pendingCommand?.execute()
        pendingCommand = null
        view.showAccumulator(accumulatorSel.get())
        println("[acc: ${accumulatorSel.get()}, op: ${operandSel.get()}]")
    }

    override fun onClearPressed() {
        println("onClearPressed()")
        ClearCommand(accumulatorSel, operandSel).execute()
        view.showAccumulator(accumulatorSel.get())
        view.showCurrentOperand(operandSel.get())
    }
}