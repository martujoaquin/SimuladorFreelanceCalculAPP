package com.example.simuladorfreelance

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProjectActivity : AppCompatActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_project)


        //TRAIGO EL TEXT VIEW DEL NOMBRE
        val tvProjectName = findViewById<TextView>(R.id.tvProjectName)
        val name = intent.getStringExtra("name") ?: "Sin nombre"
        tvProjectName.text = "Nombre del proyecto: $name"

        //TRAIGO EL TEXT VIEW DEL MULTIPLICADOR
        val tvMultiplier = findViewById<TextView>(R.id.tvMultiplier)
        val multiplier = intent.getDoubleExtra("multiplier", 1.0)
        val complexityText = intent.getStringExtra("complexityText") ?: "Baja"
        tvMultiplier.text = "Complejidad: $complexityText (x$multiplier)"

        //TRAIGO EL TEXT VIEW DE URGENTE
        val tvUrgent = findViewById<TextView>(R.id.tvUrgent)
        val urgent = intent.getBooleanExtra("urgent", false)
        val urgentText = if(urgent) "SI (+30%)" else "NO"
        tvUrgent.text = "¿Es urgente?: $urgentText"

        //TRAIGO EL TEXT VIEW DE VALOR DE LA HORA
        val tvHourlyRate = findViewById<TextView>(R.id.tvHourlyRate)
        val hourlyRate = intent.getDoubleExtra("rate", 0.0)
        tvHourlyRate.text = "Valor de la hora: $%.2f".format(hourlyRate)

        //CALCULO TOTAL
        val tvTotal = findViewById<TextView>(R.id.tvTotal)
        val multiUrgent = if(urgent) 1.3 else 1.0
        val total = hourlyRate * multiplier * multiUrgent
        tvTotal.text = "$%.2f".format(total)

        //BOTON DE VOLVER
        val btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }
}