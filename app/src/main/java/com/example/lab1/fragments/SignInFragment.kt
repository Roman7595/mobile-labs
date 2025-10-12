package com.example.lab1.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs

import com.example.lab1.MainActivity
import com.example.lab1.R
import com.example.lab1.databinding.FragmentSignInBinding
import com.example.lab1.extensions.debugging

class SignInFragment : Fragment(R.layout.fragment_sign_in) {
    private var _binding: FragmentSignInBinding? = null
    private val binding: FragmentSignInBinding
        get() = _binding ?: throw RuntimeException()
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
        _binding = null
        debugging("onDestroy")
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        debugging("onCreate")

        _binding = FragmentSignInBinding.bind(view)

        passwrd = binding.editTextTextPassword
        email = binding.editTextTextEmailAddress
        cmfirmButtn = binding.button
        login = binding.textViewlogin1

        toRegistration = binding.textView

        toRegistration.setOnClickListener{
            findNavController().navigate(R.id.action_signInFragment_to_signUpFragment)
        }


        login.visibility = View.GONE

        val args : SignInFragmentArgs by navArgs()

        if (args.EMAIL!=null){
            email.setText(args.EMAIL)
        }
        if (args.LOGIN!=null){
            login.visibility = View.VISIBLE
            login.text = buildString {
                append("Login: ")
                append(args.LOGIN)
            }
        }




        cmfirmButtn.setOnClickListener {
            val warning : TextView = binding.warning
            val warning2 : TextView = binding.warning2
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

                findNavController().navigate(R.id.action_signInFragment_to_homeFragment)
            }


        }
    }



}