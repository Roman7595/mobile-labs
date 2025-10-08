package com.example.lab1.extensions

import java.io.Serializable

class User : Serializable {

    fun getLogin(): String {
        return login
    }
    constructor(email: String, login: String) {
        Companion.email = email
        Companion.login = login
    }

    companion object {
        lateinit var email : String
        lateinit var login : String
    }
}