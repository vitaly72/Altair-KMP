package app.vitaliy.altair.feature.dailyspacemedia.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DailySpaceMediaScreen(
    modifier: Modifier = Modifier,
) {
    Text(
        text = "Daily Space Media",
        modifier = modifier.padding(top = 72.dp),
    )
}