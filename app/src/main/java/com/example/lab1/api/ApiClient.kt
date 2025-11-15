package com.example.lab1.api

import android.util.Log
import com.example.lab1.models.Joke
import com.example.lab1.models.JokesList
import com.example.lab1.services.JokeService
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.request
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpMethod
import io.ktor.http.URLProtocol
import io.ktor.http.path
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

object ApiClient : JokeService<Joke> {
    private val client : HttpClient by lazy{
        HttpClient {
            defaultRequest {
                url{
                    protocol = URLProtocol.HTTPS
                    host = "official-joke-api.appspot.com"
                    path("/jokes/random/")
                }
            }
            install(ContentNegotiation){
                json(
                    Json {
                        isLenient = true
                        prettyPrint = true
                        explicitNulls = false
                        ignoreUnknownKeys = true
                    }
                )
            }
            install(HttpRequestRetry){
                retryOnServerErrors(maxRetries = 3)
                exponentialDelay()
            }
            install(Logging){
                logger = Logger.DEFAULT
                level = LogLevel.HEADERS
            }
        }


    }


    override suspend fun getJokes(): List<Joke> {

        return withContext(Dispatchers.IO){
            val response : HttpResponse = client.request {
                method = HttpMethod.Get
                url{
                    path("50")
                }
            }
            Log.d("TAG", "loading in ${Thread.currentThread().name} request $response")
            Log.d("TAG", "data ${response.bodyAsText()}")
            (response.body() as List<Joke>)

        }
    }

    override fun close() {
        client.close()
    }

}