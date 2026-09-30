package app.vitaliy.altair.feature.dailyspacemedia.presentation

import altair.shared.generated.resources.Res
import altair.shared.generated.resources.daily_space_image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.vitaliy.altair.domain.model.DailySpaceMedia
import app.vitaliy.altair.util.htmlToAnnotatedString
import coil3.compose.AsyncImage
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.stringResource

@Composable
fun DailySpaceMediaScreen(
    viewModel: DailySpaceMediaViewModel = metroViewModel(),
    modifier: Modifier = Modifier,
) {
    val dailySpaceMediaState by viewModel.dailySpaceMediaState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 16.dp, top = 72.dp, end = 16.dp)
            .verticalScroll(rememberScrollState()),
    ) {
        DailySpaceMediaComponent(
            dailySpaceMediaState = dailySpaceMediaState,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun DailySpaceMediaComponent(
    dailySpaceMediaState: DailySpaceMediaUiState,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        HeaderView(modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.size(16.dp))

        when (dailySpaceMediaState) {
            DailySpaceMediaUiState.Loading -> LoadingIndicator(
                modifier = Modifier.padding(top = 16.dp),
            )

            is DailySpaceMediaUiState.Success -> {
                var isImageLoading by remember(dailySpaceMediaState.dailySpaceMedia.url) {
                    mutableStateOf(true)
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    AsyncImage(
                        model = dailySpaceMediaState.dailySpaceMedia.url,
                        contentDescription = dailySpaceMediaState.dailySpaceMedia.title,
                        modifier = Modifier.fillMaxWidth(),
                        contentScale = ContentScale.FillWidth,
                        onLoading = { isImageLoading = true },
                        onSuccess = { isImageLoading = false },
                        onError = { isImageLoading = false },
                    )

                    if (isImageLoading) {
                        LoadingIndicator()
                    }
                }

                DailySpaceMediaInfoComponent(
                    dailySpaceMedia = dailySpaceMediaState.dailySpaceMedia,
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            is DailySpaceMediaUiState.Error -> Unit
        }
    }
}

@Composable
private fun HeaderView(modifier: Modifier = Modifier) {
    Text(
        text = stringResource(Res.string.daily_space_image),
        modifier = modifier,
        style = MaterialTheme.typography.titleLarge,
        textAlign = TextAlign.Start,
    )
}

@Composable
private fun DailySpaceMediaInfoComponent(
    dailySpaceMedia: DailySpaceMedia,
    modifier: Modifier = Modifier,
) {
    val linkColor = MaterialTheme.colorScheme.primary
    val explanation = remember(dailySpaceMedia.explanation) {
        htmlToAnnotatedString(
            html = dailySpaceMedia.explanation,
            linkStyle = SpanStyle(
                color = linkColor,
                textDecoration = TextDecoration.Underline,
            ),
        )
    }

    Column(modifier = modifier.padding(top = 16.dp)) {
        Text(
            text = dailySpaceMedia.title,
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.size(16.dp))
        Text(
            text = explanation,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Justify,
        )
    }
}