package com.example.lab1.models;

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable;

@Entity(tableName = "jokes")
@Serializable
data class Joke(
    @PrimaryKey val id : Int,
    @ColumnInfo(name = "setup") val setup : String,
    @ColumnInfo(name = "punchline") val punchline : String,
    @ColumnInfo(name = "type") val type : String
){

}

