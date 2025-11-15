package com.example.lab1.models;

import kotlinx.serialization.Serializable;

@Serializable
data class Joke(
    val id : Int,
    val setup : String,
    val punchline : String,
    val type : String
)

