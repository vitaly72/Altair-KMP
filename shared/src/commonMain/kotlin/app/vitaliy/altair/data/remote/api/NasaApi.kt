package app.vitaliy.altair.data.remote.api

import app.vitaliy.altair.data.remote.dto.NasaApodDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

private const val APOD_BASE_URL = "https://science.nasa.gov"

class NasaApi(private val httpClient: HttpClient) {

    suspend fun getApod(): NasaApodDto {
        return httpClient.get("$APOD_BASE_URL/wp-json/wp/v2/apod-basic") {
            url {
                parameters.append("page", "1")
                parameters.append("per_page", "1")
            }
        }.body<List<NasaApodDto>>().first()
    }
}