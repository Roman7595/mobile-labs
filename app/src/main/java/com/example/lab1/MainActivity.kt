package com.example.lab1

import android.content.Context
import android.os.Bundle
import android.os.Environment
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.lifecycleScope
import com.example.lab1.SettingsRepo
import com.example.lab1.api.ApiClient
import com.example.lab1.extensions.TAG
import com.example.lab1.extensions.debugging
import com.example.lab1.fragments.HomeFragment.MessageAdapter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.io.IOException
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream


class MainActivity : AppCompatActivity(R.layout.activity) {
    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "set")

    lateinit var settingsRepo : SettingsRepo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        settingsRepo = SettingsRepo(dataStore)

        debugging("onCreate")

        val sharedPref =
            this.getSharedPreferences(
                getString(R.string.preference_file_key),
                MODE_PRIVATE
            )

        sharedPref.edit {
            putBoolean(getString(R.string.theme_text), false)
            putString("file_name","32")
            apply()
        }

        enableEdgeToEdge()



    }



}