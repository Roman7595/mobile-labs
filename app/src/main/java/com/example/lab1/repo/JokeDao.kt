package com.example.lab1.repo

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.lab1.models.Joke
import kotlinx.coroutines.flow.Flow

@Dao
interface JokeDao {
    @Query("DELETE FROM jokes")
    fun deleteAll()
    @Query("SELECT * FROM jokes")
    fun getAllFlow(): Flow<List<Joke>>

    @Query("SELECT * FROM jokes")
    fun getAll(): List<Joke>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entities: List<Joke>)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: Joke)

    @Delete
    suspend fun delete(user: Joke)

    @Update
    suspend fun update(user: Joke)
}