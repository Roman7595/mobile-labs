package com.example.lab1.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lab1.R
import com.example.lab1.extensions.debugging

class OnBoardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        debugging("onCreate")

        enableEdgeToEdge()
        setContentView(R.layout.activity_n_bard)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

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

    fun toLogin(v : View){
        val intent = Intent(this, SignInActivity::class.java)
        startActivity(intent)
    }
}