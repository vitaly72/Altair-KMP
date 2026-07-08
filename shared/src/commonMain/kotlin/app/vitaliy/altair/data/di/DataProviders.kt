package app.vitaliy.altair.data.di

import app.vitaliy.altair.data.datasource.NasaRemoteDataSource
import app.vitaliy.altair.data.remote.api.LaunchesApi
import app.vitaliy.altair.data.remote.api.NasaApi
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.URLProtocol
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import co.touchlab.kermit.Logger as KermitLogger

@BindingContainer
object DataProviders {

    @Provides
    fun providesHttpClient(): HttpClient = HttpClient {
        defaultRequest {
            url {
                protocol = URLProtocol.HTTPS
            }
            header(HttpHeaders.ContentType, ContentType.Application.Json)
        }

        install(HttpTimeout) {
            connectTimeoutMillis = 10_000
            socketTimeoutMillis = 30_000
            requestTimeoutMillis = 30_000
        }

        install(ContentNegotiation) {
            json(
                Json {
                    encodeDefaults = true
                    ignoreUnknownKeys = true
                    isLenient = true
                }
            )
        }

        Logging {
            level = LogLevel.ALL
            logger = object : Logger {
                override fun log(message: String) {
                    KermitLogger.d(tag = "HTTP") { message }
                }
            }
        }
    }

    @Provides
    fun providesNasaApi(httpClient: HttpClient): NasaApi {
        return NasaApi(httpClient)
    }

    @Provides
    fun providesLaunchApi(httpClient: HttpClient): LaunchesApi {
        return LaunchesApi(httpClient)
    }

    @Provides
    fun providesNasaRemoteDataSource(nasaApi: NasaApi): NasaRemoteDataSource {
        return NasaRemoteDataSource(nasaApi)
    }
}