package com.example.calculadora_ecc

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val primer_n = findViewById<TextView>(R.id.primer_n)
        val segundo_n = findViewById<TextView>(R.id.segundo_n)
        val operacion = findViewById<TextView>(R.id.operacion)
        val calcular = findViewById<Button>(R.id.btmigual)

        val borrar = findViewById<Button>(R.id.btmborr)

        val resultado = findViewById<TextView>(R.id.resultado)

        var sig = false

        val numeros = listOf(
            R.id.btm0, R.id.btm1, R.id.btm2, R.id.btm3, R.id.btm4,
            R.id.btm5, R.id.btm6, R.id.btm7, R.id.btm8, R.id.btm9
        )

        val operaciones = listOf(
            R.id.btmsum, R.id.btmrest, R.id.btmdiv, R.id.btmmult
        )

        for (id in numeros) {
            findViewById<Button>(id).setOnClickListener { view ->

                val numero = (view as Button).text.toString()

                if (!sig) {
                    primer_n.text = primer_n.text.toString() + numero
                } else {
                    segundo_n.text = segundo_n.text.toString() + numero
                }
            }
        }

        for (id in operaciones) {
            findViewById<Button>(id).setOnClickListener { view ->

                val nuevaOp = (view as Button).text.toString()

                if (primer_n.text.isEmpty() && resultado.text.isNotEmpty()) {
                    primer_n.text = resultado.text
                    resultado.text = ""
                }

                if (segundo_n.text.isNotEmpty()) {

                    val n1 = primer_n.text.toString().toDouble()
                    val n2 = segundo_n.text.toString().toDouble()
                    val op = operacion.text.toString()

                    val cal = when (op) {
                        "+" -> n1 + n2
                        "-" -> n1 - n2
                        "x" -> n1 * n2
                        "/" -> n1 / n2
                        else -> 0.0
                    }

                    primer_n.text = cal.toString()
                    segundo_n.text = ""
                }

                operacion.text = nuevaOp
                sig = true
            }
        }



        calcular.setOnClickListener {
            val n1 = primer_n.text.toString().toDouble()
            val n2 = segundo_n.text.toString().toDouble()
            val op = operacion.text.toString()

            val cal = when (op) {
                "+" -> n1 + n2
                "-" -> n1 - n2
                "x" -> n1 * n2
                "/" -> n1 / n2
                else -> 0.0
            }

            primer_n.text = ""
            segundo_n.text = ""
            operacion.text = ""

            resultado.text = cal.toString()
            sig = false

        }

        borrar.setOnClickListener {
            primer_n.text = ""
            segundo_n.text = ""
            operacion.text = ""
            resultado.text = ""
            sig = false
        }

    }

}