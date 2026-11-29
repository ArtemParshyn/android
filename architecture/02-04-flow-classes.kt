sealed class TrackScreenState {
    object Loading: TrackScreenState()
    data class Content(
        val track: Track,
    ): TrackScreenState()
}

// ----

interface TracksRepository {
    fun searchTracks(expression: String): List<Track>
    suspend fun loadSomeData(): List<Track>
    suspend fun loadTrackDetail(trackId: Long): Track  // новый метод
}

// ----

class TracksRepositoryImpl(
    private val networkClient: NetworkClient
) : TracksRepository {
    
    override fun searchTracks(expression: String): List<Track> {
        // существующий код
    }
    
    override suspend fun loadSomeData(): List<Track> {
        delay(5000L)
        return emptyList()
    }
    
    override suspend fun loadTrackDetail(trackId: Long): Track {
        delay(3000L)  // симулируем задержку сети
        // Пока возвращаем тестовый трек
        return Track(
            id = trackId,
            trackName = "Test Track",
            artistName = "Test Artist",
            trackTime = "3:45"
        )
    }
}

// ----

class TrackViewModel(
    private val repository: TracksRepository // Передаём репозиторий, а не интерактор
) : ViewModel() {
    
    // Состояния экрана
    sealed class TrackScreenState {
        object Initial : TrackScreenState()   // начальное состояние, ждём действия пользователя
        object Loading : TrackScreenState()   // идёт загрузка
        data class Content(val track: Track) : TrackScreenState()  // данные загружены
    }
    
    // Остальной код...
}

// ----

...
// 1. Создаём MutableStateFlow с начальным состоянием Initial
private val _screenState = MutableStateFlow<TrackScreenState>(TrackScreenState.Initial)
val screenState: StateFlow<TrackScreenState> = _screenState.asStateFlow()

fun loadTrack(trackId: Long) {
    viewModelScope.launch {
        // 1. Переключаем состояние на Loading — пользователь увидит прогресс-бар
        _screenState.value = TrackScreenState.Loading
        
        // 2. Загружаем данные из репозитория (асинхронно, не блокируем главный поток)
        val track = repository.loadTrackDetail(trackId)
        
        // 3. Переключаем состояние на Content с данными трека
        _screenState.value = TrackScreenState.Content(track)
    }
}

// ----

sealed class TrackScreenState {
    // ... существующие состояния
    data class Error(val message: String) : TrackScreenState()
}

// ----

try {
    val track = repository.loadTrackDetail(trackId)
    _screenState.value = Content(track)
} catch (e: Exception) {
    _screenState.value = Error("Не удалось загрузить трек")
}

// ----

companion object {
    fun getViewModelFactory(): ViewModelProvider.Factory = viewModelFactory {
        initializer {
            val repository = (this[APPLICATION_KEY] as MyApplication).getTracksRepository()
            TrackViewModel(repository)
        }
    }
}

// ----

class MyApplication : Application() {
    
    // Публичный метод для получения репозитория (используется в TrackViewModel)
    fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient())
    }

    // Метод для получения интерактора (используется в других ViewModel)
    fun provideTrackSearchInteractor(): TrackSearchInteractor {
        return TrackSearchInteractorImpl(getTracksRepository())
    }
}

// ----

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.yandex.practicum.playlistmaker.MyApplication
import ru.yandex.practicum.playlistmaker.domain.api.TracksRepository
import ru.yandex.practicum.playlistmaker.domain.model.Track

class TrackViewModel(
    private val repository: TracksRepository
) : ViewModel() {
    // Состояния экрана
    sealed class TrackScreenState {
        object Initial : TrackScreenState()   // начальное состояние, ждём действия пользователя
        object Loading : TrackScreenState()   // идёт загрузка
        data class Content(val track: Track) : TrackScreenState()  // данные загружены
    }
    // 1. Создаём MutableStateFlow с начальным состоянием Initial
    private val _screenState = MutableStateFlow<TrackScreenState>(TrackScreenState.Initial)
    val screenState: StateFlow<TrackScreenState> = _screenState.asStateFlow()

    // 2. Метод для загрузки трека
    fun loadTrack(trackId: Long) {
        viewModelScope.launch {
            // 1. Переключаем состояние на Loading — пользователь увидит прогресс-бар
            _screenState.value = TrackScreenState.Loading

            // 2. Загружаем данные из репозитория (асинхронно, не блокируем главный поток)
            val track = repository.loadTrackDetail(trackId)

            // 3. Переключаем состояние на Content с данными трека
            _screenState.value = TrackScreenState.Content(track)
        }
    }

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val repository = (this[APPLICATION_KEY] as MyApplication).getTracksRepository()
                TrackViewModel(repository)
            }
        }
    }
}

// ----

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.yandex.practicum.playlistmaker.ui.search.DetailsScreen
import ru.yandex.practicum.playlistmaker.ui.theme.PlaylistmakerTheme
import ru.yandex.practicum.playlistmaker.ui.view_model.TrackViewModel

class TrackActivity : ComponentActivity() {

    private val viewModel by viewModels<TrackViewModel> { TrackViewModel.getViewModelFactory() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PlaylistmakerTheme {
                TrackScreen(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun TrackScreen(viewModel: TrackViewModel) {
    val screenState by viewModel.screenState.collectAsState()

    when (screenState) {
        is TrackViewModel.TrackScreenState.Initial -> {
            LoadingContent(
                viewModel = viewModel,
                text = "Нажмите кнопку для загрузки",
                showProgressBar = false
            )
        }
        is TrackViewModel.TrackScreenState.Loading -> {
            LoadingContent(
                viewModel = viewModel,
                text = "Загрузка...",
                showProgressBar = true
            )
        }
        is TrackViewModel.TrackScreenState.Content -> {
            val state = screenState as TrackViewModel.TrackScreenState.Content
            DetailsScreen(track = state.track)
        }
    }
}

@Composable
private fun LoadingContent(
    viewModel: TrackViewModel,
    text: String,
    showProgressBar: Boolean
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { viewModel.loadTrack(trackId = 123L) }
        ) {
            Text("Загрузить трек")
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (showProgressBar) {
            CircularProgressIndicator(modifier = Modifier.size(48.dp))
            Spacer(modifier = Modifier.height(8.dp))
        }

        Text(text)
    }
}
