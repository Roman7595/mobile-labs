package com.example.lab1.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.lab1.R
import com.example.lab1.extensions.User
import com.example.lab1.extensions.debugging

class SignInActivity : AppCompatActivity() {

    lateinit var passwrd : EditText

    lateinit var email : EditText
    lateinit var cmfirmButtn : Button
    lateinit var login : TextView

    override fun onStart() {
        super.onStart()
        debugging("onStart")
    }

    override fun onRestart() {
        super.onRestart()
        debugging("onRestart")
    }

    override fun onResume() {
        super.onResume()
        debugging("onResume")
    }

    override fun onPause() {
        super.onPause()
        debugging("onPause")
    }

    override fun onStop() {
        super.onStop()
        debugging("onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        debugging("onDestroy")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        debugging("onCreate")

        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)

        passwrd = findViewById(R.id.editTextTextPassword)
        email = findViewById(R.id.editTextTextEmailAddress)
        cmfirmButtn = findViewById(R.id.button)
        login = findViewById(R.id.textViewlogin1)

        login.visibility = View.GONE

        val mail = intent.extras?.getString("email")
        val user : User? = intent.extras?.getSerializable("user") as User?

        if (mail!=null){
            email.setText(mail)
        }
        if (user!=null){
            login.visibility = View.VISIBLE
            login.text = buildString {
                append("Login: ")
                append(User.Companion.login)
            }
        }

        cmfirmButtn.setOnClickListener {
            val warning : TextView = findViewById(R.id.warning)
            val warning2 : TextView = findViewById(R.id.warning2)
            warning.visibility = View.GONE
            warning2.visibility = View.GONE
            var isBad = false


            if (email.text.isEmpty()) {
                warning.visibility = View.VISIBLE
                warning.text = "Поле не может быть пустым"
                isBad = true
            }

            if (passwrd.text.isEmpty()) {
                warning2.visibility = View.VISIBLE
                warning2.text = "Поле не может быть пустым"
                isBad = true
            }

//            if (!(email.text.contains('@') && email.text.contains('.'))){
//                warning2.setVisibility(View.VISIBLE)
//                warning2.setText("Почта должна содержать @ и .")
//            }
            if  (!isBad){
                val next = Intent(this, HomeFragment::class.java)
                startActivity(next)
            }


        }
    }

    fun toReg(v : View){
        val intent = Intent(this, SignUpActivity::class.java)
        startActivity(intent)
    }

}