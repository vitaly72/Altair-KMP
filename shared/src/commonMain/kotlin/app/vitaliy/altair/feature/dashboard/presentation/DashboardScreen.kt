package app.vitaliy.altair.feature.dashboard.presentation

import altair.shared.generated.resources.Res
import altair.shared.generated.resources.daily_space_image
import altair.shared.generated.resources.ic_arrow_forward_24
import altair.shared.generated.resources.upcoming_launches
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.vitaliy.altair.domain.model.LaunchModel
import app.vitaliy.altair.feature.dailyspacemedia.presentation.DailySpaceMediaUiState
import coil3.compose.AsyncImage
import com.revenuecat.placeholder.PlaceholderDefaults
import com.revenuecat.placeholder.placeholder
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.datetime.TimeZone
import kotlinx.datetime.number
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import kotlin.time.Instant

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = metroViewModel(),
    modifier: Modifier = Modifier,
    onClickDailySpaceMedia: () -> Unit,
    onClickLaunches: () -> Unit,
) {
    val dailySpaceMediaState by viewModel.dailySpaceMediaState.collectAsStateWithLifecycle()
    val launchesState by viewModel.launchesState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 16.dp, top = 72.dp, end = 16.dp),
    ) {
        DailySpaceMediaComponent(
            dailySpaceMediaState = dailySpaceMediaState,
            modifier = Modifier.fillMaxWidth(),
            onClickDailySpaceMedia = onClickDailySpaceMedia,
        )
        Spacer(modifier = Modifier.height(32.dp))
        LaunchesComponent(
            launchesState = launchesState,
            modifier = Modifier.fillMaxWidth(),
            onClickLaunches = onClickLaunches,
        )
    }
}

@Composable
private fun DailySpaceMediaComponent(
    dailySpaceMediaState: DailySpaceMediaUiState,
    modifier: Modifier = Modifier,
    onClickDailySpaceMedia: () -> Unit = {},
) {
    Column(modifier = modifier) {
        Row(modifier = Modifier.clickable(enabled = true, onClick = onClickDailySpaceMedia)) {
            Text(
                text = stringResource(Res.string.daily_space_image),
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Start,
            )
            Spacer(modifier = Modifier.size(8.dp))
            Icon(
                painter = painterResource(Res.drawable.ic_arrow_forward_24),
                contentDescription = null,
                modifier = Modifier,
                tint = Color.Black,
            )
        }
        Spacer(modifier = Modifier.size(16.dp))
        when (dailySpaceMediaState) {
            DailySpaceMediaUiState.Loading -> AsyncImage(
                model = null,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(245.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .placeholder(
                        enabled = true,
                        highlight = PlaceholderDefaults.shimmer,
                        shape = RoundedCornerShape(16.dp),
                    ),
                contentScale = ContentScale.Crop,
            )

            is DailySpaceMediaUiState.Success -> AsyncImage(
                model = dailySpaceMediaState.dailySpaceMedia.url,
                contentDescription = dailySpaceMediaState.dailySpaceMedia.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(245.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop,
            )

            is DailySpaceMediaUiState.Error -> Unit
        }
    }
}

@Composable
private fun LaunchesComponent(
    launchesState: LaunchesUiState,
    modifier: Modifier = Modifier,
    onClickLaunches: () -> Unit = {},
) {
    Column(modifier = modifier) {
        Row(modifier = Modifier.clickable(enabled = true, onClick = onClickLaunches)) {
            Text(
                text = stringResource(Res.string.upcoming_launches),
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Start,
            )
            Spacer(modifier = Modifier.size(8.dp))
            Icon(
                painter = painterResource(Res.drawable.ic_arrow_forward_24),
                contentDescription = null,
                tint = Color.Black,
            )
        }
        Spacer(modifier = Modifier.size(16.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(launchesState.launches, key = { it.id }) { launch ->
                LaunchComponent(launch = launch)
            }
        }
    }
}

@Composable
private fun LaunchComponent(
    launch: LaunchModel,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.width(220.dp)) {
        AsyncImage(
            model = launch.image.thumbnailUrl.ifBlank { launch.image.imageUrl },
            contentDescription = launch.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(124.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop,
        )
        Spacer(modifier = Modifier.size(8.dp))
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
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.size(2.dp))
        Text(
            text = launch.status.name,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

private fun formatLaunchDate(net: Instant): String {
    val utcDateTime = net.toLocalDateTime(TimeZone.UTC)
    return "${utcDateTime.year}-${utcDateTime.month.number.twoDigits()}-${utcDateTime.day.twoDigits()} " +
            "${utcDateTime.hour.twoDigits()}:${utcDateTime.minute.twoDigits()} UTC"
}

private fun Int.twoDigits(): String = toString().padStart(length = 2, padChar = '0')