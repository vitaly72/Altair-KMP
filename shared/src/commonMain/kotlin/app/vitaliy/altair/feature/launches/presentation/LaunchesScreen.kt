package app.vitaliy.altair.feature.launches.presentation

import altair.shared.generated.resources.Res
import altair.shared.generated.resources.upcoming_launches
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.vitaliy.altair.domain.model.LaunchModel
import coil3.compose.AsyncImage
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.datetime.TimeZone
import kotlinx.datetime.number
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.stringResource
import kotlin.time.Instant

@Composable
fun LaunchesScreen(
    viewModel: LaunchesViewModel = metroViewModel(),
    modifier: Modifier = Modifier,
) {
    val state by viewModel.launchesState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 16.dp, top = 72.dp, end = 16.dp),
    ) {
        Text(
            text = stringResource(Res.string.upcoming_launches),
            style = MaterialTheme.typography.titleLarge,
        )
        Spacer(modifier = Modifier.size(16.dp))

        if (state.isLoading) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                LoadingIndicator()
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(state.launches, key = { it.id }) { launch ->
                    LaunchRow(launch = launch, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Composable
private fun LaunchRow(
    launch: LaunchModel,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        AsyncImage(
            model = launch.image.thumbnailUrl.ifBlank { launch.image.imageUrl },
            contentDescription = launch.name,
            modifier = Modifier
                .width(120.dp)
                .height(80.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop,
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = launch.name,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.size(4.dp))
            Text(
                text = formatLaunchDate(launch.net),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = launch.status.name,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

private fun formatLaunchDate(net: Instant): String {
    val dt = net.toLocalDateTime(TimeZone.UTC)
    return "${dt.year}-${dt.month.number.twoDigits()}-${dt.day.twoDigits()} " +
            "${dt.hour.twoDigits()}:${dt.minute.twoDigits()} UTC"
}

private fun Int.twoDigits(): String = toString().padStart(length = 2, padChar = '0')
