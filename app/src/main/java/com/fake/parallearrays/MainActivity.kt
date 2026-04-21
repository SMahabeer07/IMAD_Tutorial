package com.fake.parallearrays

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val students = arrayOf("Luthando", "Aphiwe", "Mohammed", "Rankim")
    private val grades = arrayOf(95, 82, 74, 88)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val spinner: Spinner = findViewById(R.id.studentSpinner)
        val resultText: TextView = findViewById(R.id.resultText)

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, students)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {

                val selectedName = students[position]
                var foundGrade = 0
                var i = 0

                while (i < students.size) {
                    if (students[i] == selectedName) {
                        foundGrade = grades[i]
                        break
                    }
                    i++
                }

                val feedback = when {
                    foundGrade >= 90 -> "Excellent work!"
                    foundGrade >= 80 -> "Great job!"
                    foundGrade >= 70 -> "Good effort."
                    else -> "Keep practicing!"
                }

                /* // INTERCHANGEABLE IF-STATEMENT VERSION:
                val feedback: String
                if (foundGrade >= 90) {
                    feedback = "Excellent work!"
                } else if (foundGrade >= 80) {
                    feedback = "Great job!"
                } else {
                    feedback = "Keep practicing!"
                }
                */

                resultText.text = "$selectedName scored $foundGrade. $feedback"
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {
                TODO("Not yet implemented")
            }
        }
    }
}