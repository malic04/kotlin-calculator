package com.example.mycalc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



private lateinit var onClickListener: () -> Unit

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        enableEdgeToEdge()
         lateinit var textView: TextView


        textView = findViewById(R.id.prikaz)


        val ac = findViewById<Button>(R.id.ac)
        val del = findViewById<Button>(R.id.del)
        val djeljenje = findViewById<Button>(R.id.div)
        val mnozenje = findViewById<Button>(R.id.mul)
        val zbrajanje = findViewById<Button>(R.id.plus)
        val oduzimanje = findViewById<Button>(R.id.minus)
        val equals = findViewById<Button>(R.id.equlas)
        val jedan = findViewById<Button>(R.id.btn1)
        val dva = findViewById<Button>(R.id.btn2)
        val tri = findViewById<Button>(R.id.btn3)
        val cetri = findViewById<Button>(R.id.btn4)
        val pet = findViewById<Button>(R.id.btn5)
        val sest = findViewById<Button>(R.id.btn6)
        val sedam = findViewById<Button>(R.id.btn7)
        val osam = findViewById<Button>(R.id.btn8)
        val devet = findViewById<Button>(R.id.btn9)
        val nula = findViewById<Button>(R.id.btnZero)
        val tocka = findViewById<Button>(R.id.btnDot)

        jedan.setOnClickListener { textView.append("1") }
        dva.setOnClickListener { textView.append("2") }
        tri.setOnClickListener { textView.append("3") }
        cetri.setOnClickListener { textView.append("4") }
        pet.setOnClickListener { textView.append("5") }
        sest.setOnClickListener { textView.append("6") }
        sedam.setOnClickListener { textView.append("7") }
        osam.setOnClickListener { textView.append("8") }
        devet.setOnClickListener { textView.append("9") }
        nula.setOnClickListener { textView.append("0") }
        tocka.setOnClickListener { textView.append(".") }
        zbrajanje.setOnClickListener { textView.append("+") }
        oduzimanje.setOnClickListener { textView.append("-") }
        mnozenje.setOnClickListener { textView.append("*") }
        djeljenje.setOnClickListener { textView.append("/") }

        ac.setOnClickListener { textView.text = "" }


        equals.setOnClickListener {
            val exp = textView.text.toString()

            try {
                val result = when {
                    exp.contains("+") -> {
                        exp.split("+")
                            .map { it.toDouble() }
                            .reduce { acc, d -> acc + d }
                    }

                    exp.contains("-") -> {
                        val parts = exp.split("-")
                        parts.drop(1)
                            .map { it.toDouble() }
                            .fold(parts[0].toDouble()) { acc, d -> acc - d }
                    }

                    exp.contains("*") -> {
                        exp.split("*")
                            .map { it.toDouble() }
                            .reduce { acc, d -> acc * d }
                    }

                    exp.contains("/") -> {
                        val parts = exp.split("/")
                        var r = parts[0].toDouble()
                        for (i in 1 until parts.size) {
                            val n = parts[i].toDouble()
                            if (n == 0.0) {
                                textView.text = "Error"
                                return@setOnClickListener
                            }
                            r /= n
                        }
                        r
                    }

                    else -> exp.toDouble()
                }

                textView.text =
                    if (result % 1.0 == 0.0) result.toInt().toString()
                    else result.toString()

            } catch (e: Exception) {
                textView.text = "Error"
            }
        }


        del.setOnClickListener {
            val text = textView.text.toString()
            if (text.isNotEmpty()) {
                textView.text = text.dropLast(1)
            }
        }














        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}