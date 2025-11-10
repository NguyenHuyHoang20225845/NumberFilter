package com.example.numberfilter

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNumber = findViewById<EditText>(R.id.editNumber)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val listView = findViewById<ListView>(R.id.listResult)
        val textMessage = findViewById<TextView>(R.id.textMessage)

        val adapter = ArrayAdapter<Int>(this, android.R.layout.simple_list_item_1, mutableListOf())
        listView.adapter = adapter

        val updateList = {
            val n = editNumber.text.toString().toIntOrNull() ?: 0

            if (n <= 0) {
                adapter.clear()
                textMessage.text = "Không có số nào thỏa mãn"
            } else {
                val selectedId = radioGroup.checkedRadioButtonId
                val list = (1 until n).filter {
                    when (selectedId) {
                        R.id.rbOdd -> it % 2 != 0
                        R.id.rbEven -> it % 2 == 0
                        R.id.rbPrime -> isPrime(it)
                        R.id.rbPerfect -> isPerfect(it)
                        R.id.rbSquare -> isSquare(it)
                        R.id.rbFibo -> isFibo(it)
                        else -> false
                    }
                }

                if (list.isEmpty()) {
                    textMessage.text = "Không có số nào thỏa mãn"
                    adapter.clear()
                } else {
                    textMessage.text = ""
                    adapter.clear()
                    adapter.addAll(list)
                }
            }
        }


        fun refresh() = updateList()

        editNumber.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = refresh()
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        radioGroup.setOnCheckedChangeListener { _, _ -> refresh() }
    }

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        for (i in 2..sqrt(n.toDouble()).toInt()) if (n % i == 0) return false
        return true
    }

    private fun isPerfect(n: Int): Boolean {
        val sum = (1 until n).filter { n % it == 0 }.sum()
        return sum == n
    }

    private fun isSquare(n: Int): Boolean {
        val r = sqrt(n.toDouble()).toInt()
        return r * r == n
    }

    private fun isFibo(n: Int): Boolean {
        fun isSquare(x: Int) = kotlin.math.sqrt(x.toDouble()).toInt().let { it * it == x }
        return isSquare(5 * n * n + 4) || isSquare(5 * n * n - 4)
    }
}
