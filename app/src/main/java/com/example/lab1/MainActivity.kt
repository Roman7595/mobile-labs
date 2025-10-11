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

    companion object {
        const val JUMP_TO_HOME = 1
        const val JUMP_FROM_SIGN_UP = 2
        const val JUMP_TO_SIGN_IN = 3
        const val JUMP_TO_SIGN_UP = 4


        const val EMAIL : String = "EMAIL"
        const val LOGIN : String = "LOGIN"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        debugging("onCreate")

        enableEdgeToEdge()

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .add(R.id.main, OnBoardFragment::class.java,null)
                .commit()

        }

    }

    fun navigate (jump : Int, args: Bundle? = null) : Unit {
        when (jump) {
            JUMP_TO_SIGN_IN -> {
                debugging("Open fragment to sign in")
                supportFragmentManager
                    .beginTransaction()
                    .setReorderingAllowed(true)
                    .replace(R.id.main, SignInFragment::class.java,null)
                    .addToBackStack("SignInFragment")
                    .commit()
            }
            JUMP_TO_SIGN_UP -> {
                debugging("Open fragment to sign in")

                supportFragmentManager
                    .beginTransaction()
                    .setReorderingAllowed(true)
                    .replace(R.id.main, SignUpFragment::class.java,null)
                    .addToBackStack("SignUpFragment")
                    .commit()

            }
            JUMP_TO_HOME -> {
                debugging("Open fragment with recycle view list")

                supportFragmentManager
                    .beginTransaction()
                    .setReorderingAllowed(true)
                    .replace(R.id.main, HomeFragment::class.java,null)
                    .addToBackStack("HomeFragment")
                    .commit()
            }

            JUMP_FROM_SIGN_UP -> {
                debugging("Return to start fragment with registration data")

                if (args != null) supportFragmentManager.popBackStack()
                supportFragmentManager
                    .beginTransaction()
                    .replace(R.id.main, SignInFragment::class.java,args)
                    .addToBackStack("SignInFragment")
                    .commit()


            }


            else ->{debugging("Navigate Error")}
        }
    }
}