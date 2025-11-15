package com.example.lab1.models

import kotlinx.serialization.Serializable

@Serializable
data class JokesList (val jokes: List<Joke> = listOf<Joke>())