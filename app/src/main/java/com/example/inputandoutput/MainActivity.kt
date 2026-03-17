package com.example.inputandoutput

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



class MainActivity : AppCompatActivity() {
    @SuppressLint("WrongViewCast", "MissingInflatedId", "UseSwitchCompatOrMaterialCode")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val clickmebutton = findViewById<Button>(R.id.clickmebutton)
        val welcometext = findViewById<TextView>(R.id.welcometext)
        val nametext = findViewById<EditText>(R.id.nametext)
        val frenchswitch = findViewById<Switch>(R.id.frenchswitch)

        clickmebutton?.setOnClickListener {
            Toast.makeText(
                this@MainActivity,
                "Button clicked", Toast.LENGTH_LONG
            ).show()
            var greeting: String
            var french: Boolean = frenchswitch.isChecked
            if (french) {
                greeting = "Bonjour,${nametext.text}!"
            } else {
                if (nametext.text.toString()== "Sam"||
                    nametext.text.toString() == "Samantha") {
                    greeting = "Yo, $(nametext.text)!"
                } else {
                    greeting = "Greetings, $(nametext.text)!"
                    }
                }
                
                
            }


            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }