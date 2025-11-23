package com.example.weterynarz

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val imienazwisko = findViewById<EditText>(R.id.imienazwiskoedittext)
        val lista = findViewById<ListView>(R.id.lista)
        val wiekzwierzaka = findViewById<TextView>(R.id.wiekzwierzaka)
        val suwak = findViewById<SeekBar>(R.id.suwak)
        val celwizyty = findViewById<EditText>(R.id.celwizytyedittext)
        val przycisk = findViewById<Button>(R.id.przycisk)
        val podsumowanie = findViewById<TextView>(R.id.podsumowanie)

        val zwierzetalista = listOf("Pies", "Kot", "Świnka morska")
        var gatunek = ""


        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, zwierzetalista)
        lista.adapter = adapter



        suwak.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                wiekzwierzaka.text = "$progress"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        lista.setOnItemClickListener { _, _,  position, _ ->
            when(position){
                0 -> {
                    suwak.progress = 18
                    gatunek = "pies"
                }
                1 -> {
                    suwak.progress = 20
                    gatunek = "kot"
                }
                2 -> {
                    suwak.progress = 8
                    gatunek = "świnka morska"
                }
            }
        }


        przycisk.setOnClickListener {
            val imienazwiskostr = imienazwisko.text.toString()
            val celwizytystr = celwizyty.text.toString()
            val wiekzwierzakastr = wiekzwierzaka.text.toString()

            podsumowanie.text = "Imie i Nazwisko: $imienazwiskostr , Cel wizyty: $celwizytystr Wiek: $wiekzwierzakastr $gatunek"
        }

    }
}