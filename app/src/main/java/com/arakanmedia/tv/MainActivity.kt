package com.arakanmedia.tv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.arakanmedia.tv.data.Channel
import com.arakanmedia.tv.data.PlaylistRepository
import com.arakanmedia.tv.ui.screens.HomeScreen
import com.arakanmedia.tv.ui.screens.HomeUiState
import com.arakanmedia.tv.ui.screens.PlayerScreen
import com.arakanmedia.tv.ui.theme.ArakanMediaTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val repository = PlaylistRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ArakanMediaTheme {
                val scope = rememberCoroutineScope()
                var uiState by remember { mutableStateOf<HomeUiState>(HomeUiState.Loading) }
                var activeChannel by remember { mutableStateOf<Channel?>(null) }

                fun loadPlaylist() {
                    uiState = HomeUiState.Loading
                    scope.launch {
                        repository.fetchChannels()
                            .onSuccess { channels ->
                                uiState = HomeUiState.Success(channels)
                            }
                            .onFailure { error ->
                                uiState = HomeUiState.Error(
                                    error.localizedMessage ?: "Network error"
                                )
                            }
                    }
                }

                LaunchedEffect(Unit) {
                    loadPlaylist()
                }

                val playing = activeChannel
                if (playing != null) {
                    PlayerScreen(
                        channel = playing,
                        onBack = { activeChannel = null }
                    )
                } else {
                    HomeScreen(
                        uiState = uiState,
                        onRetry = { loadPlaylist() },
                        onChannelClick = { channel -> activeChannel = channel }
                    )
                }
            }
        }
    }
}
