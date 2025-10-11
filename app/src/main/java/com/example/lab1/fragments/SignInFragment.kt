package com.example.lab1.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.lab1.MainActivity
import com.example.lab1.R
import com.example.lab1.extensions.debugging

class SignInFragment : Fragment(R.layout.activity_sign_in) {

    lateinit var passwrd : EditText

    lateinit var email : EditText
    lateinit var cmfirmButtn : Button
    lateinit var login : TextView

    lateinit var toRegistration : TextView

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

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        debugging("onCreate")


        passwrd = view.findViewById(R.id.editTextTextPassword)
        email = view.findViewById(R.id.editTextTextEmailAddress)
        cmfirmButtn = view.findViewById(R.id.button)
        login = view.findViewById(R.id.textViewlogin1)

        toRegistration = view.findViewById(R.id.textView)

        toRegistration.setOnClickListener{
            (activity as MainActivity).navigate(MainActivity.JUMP_TO_SIGN_UP)
        }


        login.visibility = View.GONE


        if (arguments != null && requireArguments().containsKey(MainActivity.LOGIN) or requireArguments().containsKey(MainActivity.EMAIL)){
            val mail : String? = requireArguments().getString(MainActivity.EMAIL)
            val loginName : String? = requireArguments().getString(MainActivity.LOGIN)
            if (mail!=null){
                email.setText(mail)
            }
            if (loginName!=null){
                login.visibility = View.VISIBLE
                login.text = buildString {
                    append("Login: ")
                    append(loginName)
                }
            }
        }



        cmfirmButtn.setOnClickListener {
            val warning : TextView = view.findViewById(R.id.warning)
            val warning2 : TextView = view.findViewById(R.id.warning2)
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
                (activity as MainActivity).navigate(MainActivity.JUMP_TO_HOME)
            }


        }
    }



}