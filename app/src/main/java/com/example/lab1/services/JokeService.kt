package com.example.lab1.services

import io.ktor.utils.io.core.Closeable


interface JokeService<T> : Closeable {
    suspend fun getJokes() : List<T>
}