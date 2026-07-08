package app.vitaliy.altair.data.remote.api

import app.vitaliy.altair.data.remote.dto.LaunchesResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

private const val LAUNCH_LIBRARY_BASE_URL = "https://ll.thespacedevs.com/2.3.0"

class LaunchesApi(private val httpClient: HttpClient) {

    suspend fun getUpcomingLaunches(limit: Int = 5): LaunchesResponseDto {
        return httpClient.get("$LAUNCH_LIBRARY_BASE_URL/launches/upcoming/") {
            url {
                parameters.append("limit", limit.coerceIn(1, 20).toString())
                parameters.append("mode", "list")
            }
        }.body()
    }
}