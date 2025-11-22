package com.example.lab1

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.lifecycleScope
import androidx.room.Room

import com.example.lab1.extensions.debugging
import com.example.lab1.repo.JokeDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class MainActivity : AppCompatActivity(R.layout.activity) {
    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "set")
    lateinit var db : JokeDatabase
    lateinit var settingsRepo : SettingsRepo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        db = Room.databaseBuilder(
            applicationContext,
            JokeDatabase::class.java, "jokes"
        ).build()

//        lifecycleScope.launch(Dispatchers.IO) {
//            db.jokeDao().deleteAll()
//        }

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