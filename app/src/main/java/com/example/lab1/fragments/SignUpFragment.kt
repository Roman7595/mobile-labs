package com.example.lab1.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.addCallback
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.lab1.MainActivity
import com.example.lab1.R
import com.example.lab1.databinding.FragmentSignUpBinding
import com.example.lab1.extensions.debugging

class   SignUpFragment : Fragment(R.layout.fragment_sign_up) {

    lateinit var login : EditText
    lateinit var passwrd : EditText
    lateinit var rePasswrd : EditText

    lateinit var email : EditText
    lateinit var cmfirmButtn : Button
    lateinit var toLogin : TextView

    private var _binding: FragmentSignUpBinding? = null
    private val binding: FragmentSignUpBinding
        get() = _binding ?: throw RuntimeException()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        debugging("onViewCreated")

        _binding = FragmentSignUpBinding.bind(view)

        login = binding.editTextText
        passwrd = binding.editTextTextPassword
        rePasswrd = binding.editTextTextPassword2
        email = binding.editTextTextEmailAddress
        cmfirmButtn = binding.button
        toLogin = binding.textView

        requireActivity().onBackPressedDispatcher.addCallback(this) {
            findNavController().popBackStack()
        }

        toLogin.setOnClickListener{
            findNavController().navigate(R.id.action_signUpFragment_to_signInFragment2)
        }

        cmfirmButtn.setOnClickListener {
            val warning : TextView = binding.warning
            val warning2 : TextView = binding.warning2
            val warning3 : TextView = binding.warning3
            val warning4 : TextView = binding.warning4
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
                val action = SignUpFragmentDirections.actionSignUpFragmentToSignInFragment2(
                    LOGIN = binding.editTextText.text.toString(),
                    EMAIL = (binding.editTextTextEmailAddress.text.toString()))

                findNavController().navigate(action)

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
        _binding = null
        debugging("onDestroy")
    }
}