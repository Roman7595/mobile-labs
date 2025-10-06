package com.example.lab1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignInActivity : AppCompatActivity() {

    lateinit var passwrd : EditText

    lateinit var email : EditText
    lateinit var cmfirmButtn : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)

        passwrd = findViewById(R.id.editTextTextPassword)
        email = findViewById(R.id.editTextTextEmailAddress)
        cmfirmButtn = findViewById(R.id.button)


        cmfirmButtn.setOnClickListener {
            var warning : TextView = findViewById(R.id.warning)
            var warning2 : TextView = findViewById(R.id.warning2)
            warning.setVisibility(View.GONE)
            warning2.setVisibility(View.GONE)

            if (email.text.isEmpty()) {
                warning.setVisibility(View.VISIBLE)
                warning.setText("Поле не может быть пустым")
            }

            if (passwrd.text.isEmpty()) {
                warning2.setVisibility(View.VISIBLE)
                warning2.setText("Поле не может быть пустым")
            }

//            if (!(email.text.contains('@') && email.text.contains('.'))){
//                warning2.setVisibility(View.VISIBLE)
//                warning2.setText("Почта должна содержать @ и .")
//            }

        }
    }
}