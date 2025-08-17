package com.example.tpohm

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtTensao = findViewById<EditText>(R.id.edt_tensao)
        val edtResistencia = findViewById<EditText>(R.id.edt_resistencia)
        val edtCorrente = findViewById<EditText>(R.id.edt_corrente)
        val btnCalc = findViewById<Button>(R.id.btn_calc)
        val txvResultado = findViewById<TextView>(R.id.txv_resultado)

        btnCalc.setOnClickListener {
            val strTensao = edtTensao.text.toString()
            val strResistencia = edtResistencia.text.toString()
            val strCorrente = edtCorrente.text.toString()


            txvResultado.text = "" // Limpa resultado anterior


                if (strTensao.isEmpty()) {

                    val resistencia = strResistencia.toDouble()
                    val corrente = strCorrente.toDouble()
                    val tensaoCalculada = resistencia * corrente

                    txvResultado.text = "Tensão (V): $tensaoCalculada}"
                }
                else if (strResistencia.isEmpty()) {

                    val tensao = strTensao.toDouble()
                    val corrente = strCorrente.toDouble()
                    val resistenciaCalculada = tensao / corrente
                    txvResultado.text = "Resistência (Ω): $resistenciaCalculada"
                }
                else if (strCorrente.isEmpty()) {
                    val tensao = strTensao.toDouble()
                    val resistencia = strResistencia.toDouble()
                    val correnteCalculada = tensao / resistencia
                    txvResultado.text = "Corrente (A): $correnteCalculada"
                }

        }
    }
}