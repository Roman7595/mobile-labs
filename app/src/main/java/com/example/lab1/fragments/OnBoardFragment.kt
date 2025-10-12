package com.example.lab1.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.lab1.R
import com.example.lab1.databinding.FragmentOnBoardBinding
import com.example.lab1.databinding.FragmentSignUpBinding
import com.example.lab1.extensions.debugging

class OnBoardFragment : Fragment(R.layout.fragment_on_board) {
    private var _binding: FragmentOnBoardBinding? = null
    private val binding: FragmentOnBoardBinding
        get() = _binding ?: throw RuntimeException()
    lateinit var button : Button


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        debugging("onViewCreated")

        _binding = FragmentOnBoardBinding.bind(view)

        button = binding.button
        button.setOnClickListener {
             findNavController().navigate(R.id.action_OnBoardFragment_to_signInFragment)
        }

        ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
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