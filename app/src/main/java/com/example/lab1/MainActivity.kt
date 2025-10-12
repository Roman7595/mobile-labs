package com.example.lab1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentContainerView
import com.example.lab1.extensions.debugging
import com.example.lab1.fragments.HomeFragment
import com.example.lab1.fragments.OnBoardFragment
import com.example.lab1.fragments.SignInFragment
import com.example.lab1.fragments.SignUpFragment

class MainActivity : AppCompatActivity(R.layout.activity) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        debugging("onCreate")

        enableEdgeToEdge()

    }


}