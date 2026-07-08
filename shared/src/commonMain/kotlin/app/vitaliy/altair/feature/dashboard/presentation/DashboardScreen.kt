package app.vitaliy.altair.feature.dashboard.presentation

import altair.shared.generated.resources.Res
import altair.shared.generated.resources.daily_space_image
import altair.shared.generated.resources.ic_arrow_forward_24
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.vitaliy.altair.domain.model.DailySpaceMedia
import coil3.compose.AsyncImage
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = metroViewModel(),
    modifier: Modifier = Modifier,
    onClickDailySpaceMedia: () -> Unit,
) {
    val state by viewModel.dailySpaceMediaState.collectAsStateWithLifecycle()

    when (state) {
        is DashboardUiState.Loading -> DashboardLoadingComponent(modifier = modifier)
        is DashboardUiState.Success -> DailySpaceMediaComponent(
            dailySpaceMedia = (state as DashboardUiState.Success).dailySpaceMedia,
            modifier = modifier,
            onClickMore = onClickDailySpaceMedia
        )
    }
}

@Composable
private fun DashboardLoadingComponent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        LoadingIndicator(
            modifier = Modifier.size(48.dp),
            color = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

@Composable
private fun DailySpaceMediaComponent(
    dailySpaceMedia: DailySpaceMedia,
    modifier: Modifier = Modifier,
    onClickMore: () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 16.dp, top = 72.dp, end = 16.dp),
    ) {
        Row(modifier = Modifier.clickable(enabled = true, onClick = onClickMore)) {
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
        AsyncImage(
            model = dailySpaceMedia.url,
            contentDescription = dailySpaceMedia.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(245.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop,
        )
    }
}