package com.example.lab1

import android.os.Bundle
import android.provider.ContactsContract
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.transition.Visibility
import com.example.lab1.extensions.debugging

class   SignUpActivity : AppCompatActivity() {
    lateinit var login : EditText
    lateinit var passwrd : EditText
    lateinit var rePasswrd : EditText

    lateinit var email : EditText
    lateinit var cmfirmButtn : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)

        login = findViewById(R.id.editTextText)
        passwrd = findViewById(R.id.editTextTextPassword)
        rePasswrd = findViewById(R.id.editTextTextPassword2)
        email = findViewById(R.id.editTextTextEmailAddress)
        cmfirmButtn = findViewById(R.id.button)


        cmfirmButtn.setOnClickListener {
            var warning : TextView = findViewById(R.id.warning)
            var warning2 : TextView = findViewById(R.id.warning2)
            var warning3 : TextView = findViewById(R.id.warning3)
            var warning4 : TextView = findViewById(R.id.warning4)
            warning.setVisibility(View.GONE)
            warning2.setVisibility(View.GONE)
            warning3.setVisibility(View.GONE)
            warning4.setVisibility(View.GONE)

            if (!(passwrd.text.toString().equals(rePasswrd.text.toString()))){

                warning4.setVisibility(View.VISIBLE)
                warning4.setText("Пароли должны совпадать")
            }
            if (login.text.isEmpty()) {
                warning.setVisibility(View.VISIBLE)
                warning.setText("Поле не может быть пустым")
            }
            if (email.text.isEmpty()) {
                warning2.setVisibility(View.VISIBLE)
                warning2.setText("Поле не может быть пустым")
            }
            if (passwrd.text.isEmpty()) {
                warning3.setVisibility(View.VISIBLE)
                warning3.setText("Поле не может быть пустым")
            }
            if (rePasswrd.text.isEmpty()) {
                warning4.setVisibility(View.VISIBLE)
                warning4.setText("Поле не может быть пустым")
            }

//            if(login.text.length < 3){
//                warning.setVisibility(View.VISIBLE)
//                warning.setText("Логин должен содержать 3 и более символов")
//            }
//            if (!(email.text.contains('@') && email.text.contains('.'))){
//                warning2.setVisibility(View.VISIBLE)
//                warning2.setText("Почта должна содержать @ и .")
//            }

        }

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
    }
}