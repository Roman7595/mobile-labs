package com.example.lab1.repo

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.lab1.models.Joke

@Database(entities = [Joke::class], version = 1)
abstract class JokeDatabase : RoomDatabase() {
    abstract fun jokeDao() : JokeDao
}
