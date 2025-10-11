package com.example.lab1.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.Fragment
import com.example.lab1.MainActivity
import com.example.lab1.R
import com.example.lab1.extensions.User
import com.example.lab1.extensions.debugging

class   SignUpFragment : Fragment(R.layout.activity_sign_up) {
    lateinit var login : EditText
    lateinit var passwrd : EditText
    lateinit var rePasswrd : EditText

    lateinit var email : EditText
    lateinit var cmfirmButtn : Button
    lateinit var toLogin : TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        debugging("onViewCreated")

        login = view.findViewById(R.id.editTextText)
        passwrd = view.findViewById(R.id.editTextTextPassword)
        rePasswrd = view.findViewById(R.id.editTextTextPassword2)
        email = view.findViewById(R.id.editTextTextEmailAddress)
        cmfirmButtn = view.findViewById(R.id.button)
        toLogin = view.findViewById(R.id.textView)

        toLogin.setOnClickListener{
            (activity as MainActivity).navigate(MainActivity.JUMP_TO_SIGN_IN)
        }

        cmfirmButtn.setOnClickListener {
            val warning : TextView = view.findViewById(R.id.warning)
            val warning2 : TextView = view.findViewById(R.id.warning2)
            val warning3 : TextView = view.findViewById(R.id.warning3)
            val warning4 : TextView = view.findViewById(R.id.warning4)
            var isBad = false
            warning.visibility = View.GONE
            warning2.visibility = View.GONE
            warning3.visibility = View.GONE
            warning4.visibility = View.GONE

//            if (!(passwrd.text.toString().equals(rePasswrd.text.toString()))){
//
//                warning4.setVisibility(View.VISIBLE)
//                warning4.setText("Пароли должны совпадать")
//            }
            if (login.text.isEmpty()) {
                warning.visibility = View.VISIBLE
                warning.text = "Поле не может быть пустым"
                isBad = true
            }
            if (email.text.isEmpty()) {
                warning2.visibility = View.VISIBLE
                warning2.text = "Поле не может быть пустым"
                isBad = true
            }
            if (passwrd.text.isEmpty()) {
                warning3.visibility = View.VISIBLE
                warning3.text = "Поле не может быть пустым"
                isBad = true
            }
            if (rePasswrd.text.isEmpty()) {
                warning4.visibility = View.VISIBLE
                warning4.text = "Поле не может быть пустым"
                isBad = true
            }
            if (!isBad){
                val args = Bundle()
                args.putString(MainActivity.EMAIL,email.text.toString())
                args.putString(MainActivity.LOGIN,login.text.toString())
                (activity as MainActivity).navigate(MainActivity.JUMP_FROM_SIGN_UP,args)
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





    override fun onStart() {
        super.onStart()
        debugging("onStart")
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
}