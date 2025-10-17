package com.example.devexchangemvp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import com.example.devexchangemvp.model.CalculatorModelImpl
import com.example.devexchangemvp.model.Operator
import com.example.devexchangemvp.presenter.CalculatorPresenter
import com.example.devexchangemvp.view.CalculatorView

class CalculatorActivity : ComponentActivity(), CalculatorView {

    private lateinit var presenter: CalculatorPresenter



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)
        val model = CalculatorModelImpl()
        presenter = CalculatorPresenter(model, this)

        findViewById<Button>(R.id.btn0).setOnClickListener { presenter.onDigitPressed(0) }
        findViewById<Button>(R.id.btn1).setOnClickListener { presenter.onDigitPressed(1) }
        findViewById<Button>(R.id.btn2).setOnClickListener { presenter.onDigitPressed(2) }
        findViewById<Button>(R.id.btn3).setOnClickListener { presenter.onDigitPressed(3) }
        findViewById<Button>(R.id.btn4).setOnClickListener { presenter.onDigitPressed(4) }
        findViewById<Button>(R.id.btn5).setOnClickListener { presenter.onDigitPressed(5) }
        findViewById<Button>(R.id.btn6).setOnClickListener { presenter.onDigitPressed(6) }
        findViewById<Button>(R.id.btn7).setOnClickListener { presenter.onDigitPressed(7) }
        findViewById<Button>(R.id.btn8).setOnClickListener { presenter.onDigitPressed(8) }
        findViewById<Button>(R.id.btn9).setOnClickListener { presenter.onDigitPressed(9) }

        findViewById<Button>(R.id.btnPlus).setOnClickListener { presenter.onOperatorPressed(Operator.ADD) }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { presenter.onOperatorPressed(Operator.SUBTRACT) }
        findViewById<Button>(R.id.btnMul).setOnClickListener { presenter.onOperatorPressed(Operator.MULTIPLY) }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { presenter.onOperatorPressed(Operator.DIVIDE) }

        findViewById<Button>(R.id.btnEq).setOnClickListener { presenter.onEqualsPressed() }
        findViewById<Button>(R.id.btnC).setOnClickListener { presenter.onClearPressed() }
    }

    override fun setPresenter(presenter: CalculatorPresenter) {
        this.presenter = presenter
    }

    override fun showCurrentOperand(value: Double) {
        findViewById<TextView>(R.id.txtDisplay).text = value.toString()
        println("showCurrentOperand $value")
    }

    override fun showAccumulator(value: Double) {
        findViewById<TextView>(R.id.txtDisplay).text = value.toString()
        println("showAccumulator $value")
    }
}

