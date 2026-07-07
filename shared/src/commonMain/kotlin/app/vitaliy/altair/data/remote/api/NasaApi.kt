package app.vitaliy.altair.data.remote.api

import app.vitaliy.altair.data.remote.dto.NasaApodDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

private const val NASA_API_BASE_URL = "https://api.nasa.gov"
private const val NASA_API_KEY = "DEMO_KEY"

class NasaApi(private val httpClient: HttpClient) {

    suspend fun getApod(): NasaApodDto {
        return httpClient.get("$NASA_API_BASE_URL/planetary/apod") {
            url {
                parameters.append("api_key", NASA_API_KEY)
            }
        }.body()
    }
}