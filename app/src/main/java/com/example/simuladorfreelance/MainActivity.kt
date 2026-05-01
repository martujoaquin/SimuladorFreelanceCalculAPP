package com.example.simuladorfreelance

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.widget.CheckBox
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var editTextProjectName: EditText
    lateinit var editTextHourlyRate: EditText
    lateinit var radioGroupComplexity: RadioGroup
    lateinit var checkUrgent: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //TRAIGO TODAS LAS ETIQUETAS
        editTextProjectName = findViewById<EditText>(R.id.editTextProjectName)
        editTextHourlyRate = findViewById<EditText>(R.id.editTextHourlyRate)
        radioGroupComplexity = findViewById<RadioGroup>(R.id.radioGroupComplexity)
        checkUrgent = findViewById<CheckBox>(R.id.checkUrgent)
        val btnProject = findViewById<Button>(R.id.btnProject)

        //RADIOGROUP EN NEGRITA
        val radioLow = findViewById<RadioButton>(R.id.radioLow)
        val radioMedium = findViewById<RadioButton>(R.id.radioMedium)
        val radioHigh = findViewById<RadioButton>(R.id.radioHigh)

        radioLow.setTypeface(null, Typeface.BOLD)

        radioGroupComplexity.setOnCheckedChangeListener { _, checkedId ->
            //reseteo todos
            radioLow.setTypeface(null, Typeface.NORMAL)
            radioMedium.setTypeface(null, Typeface.NORMAL)
            radioHigh.setTypeface(null, Typeface.NORMAL)

            //pongo en negrita el seleccionado
            when(checkedId) {
                R.id.radioLow -> radioLow.setTypeface(null, Typeface.BOLD)
                R.id.radioMedium -> radioMedium.setTypeface(null, Typeface.BOLD)
                R.id.radioHigh -> radioHigh.setTypeface(null, Typeface.BOLD)
            }
        }

        //CHECKBOX EN NEGRITA
        val textUrgent = findViewById<TextView>(R.id.textUrgent)

        checkUrgent.setOnCheckedChangeListener { _, isChecked ->
            if(isChecked) {
                textUrgent.setTypeface(null, Typeface.BOLD)
            } else {
                textUrgent.setTypeface(null, Typeface.NORMAL)
            }
        }

        //RESUELVO EL BOTON
        btnProject.setOnClickListener {
            val name = editTextProjectName.text.toString().trim()

            val rate = editTextHourlyRate.text.toString().trim()

            if(name.isEmpty()) {
                editTextProjectName.error = getString(R.string.error_empty_name)
                return@setOnClickListener
            }

            if(rate.isEmpty()) {
                editTextHourlyRate.error = getString(R.string.error_empty_rate)
                return@setOnClickListener
            }

            val hourlyRate = rate.toDoubleOrNull()

            if(hourlyRate == null || hourlyRate <= 0) {
                editTextHourlyRate.error = getString(R.string.error_invalid_rate)
                return@setOnClickListener
            }

            val multiplier = when(radioGroupComplexity.checkedRadioButtonId) {
                R.id.radioLow -> 1.0
                R.id.radioMedium -> 1.5
                R.id.radioHigh -> 2.0
                else -> 1.0
            }

            val complexityText = when {
                radioLow.isChecked -> "Baja"
                radioMedium.isChecked -> "Media"
                radioHigh.isChecked -> "Alta"
                else -> "Baja"
            }

            val urgent = checkUrgent.isChecked

            val intent = Intent(this, ProjectActivity::class.java)
            intent.putExtra("name", name)
            intent.putExtra("rate", hourlyRate)
            intent.putExtra("multiplier", multiplier)
            intent.putExtra("complexityText", complexityText)
            intent.putExtra("urgent", urgent)

            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()

        editTextProjectName.text.clear()
        editTextHourlyRate.text.clear()
        radioGroupComplexity.check(R.id.radioLow)
        checkUrgent.isChecked = false
    }
}
