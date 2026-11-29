import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import ru.yandex.practicum.playlistmaker.MyApplication
import ru.yandex.practicum.playlistmaker.domain.api.TrackSearchInteractor

package ru.yandex.practicum.playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.yandex.practicum.playlistmaker.MyApplication
import ru.yandex.practicum.playlistmaker.domain.api.TrackSearchInteractor

class TrackViewModel(
    private val tracksInteractor: TrackSearchInteractor,
) : ViewModel() {
    // 1
    private var _loadingStateFlow = MutableStateFlow(true)

    // 2
    fun getLoadingStateFlow(): StateFlow<Boolean> = _loadingStateFlow.asStateFlow()

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val interactor = (this[APPLICATION_KEY] as MyApplication).provideTrackSearchInteractor()

                TrackViewModel(interactor)
            }
        }
    }
}

// ----

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import ru.yandex.practicum.playlistmaker.ui.theme.PlaylistmakerTheme
import ru.yandex.practicum.playlistmaker.ui.view_model.TrackViewModel

class TrackActivity : ComponentActivity() {
    private val viewModel by viewModels<TrackViewModel> { TrackViewModel.getViewModelFactory() }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistmakerTheme {
                // Выставим пока просто пустой Compose-экран
                EmptyScreen()
            }
        }
        lifecycleScope.launch {
            viewModel.getLoadingStateFlow().collect { isLoading ->
                onLoadingStateChanged(isLoading)
            }
        }
    }

    private fun onLoadingStateChanged(isLoading: Boolean) {
        // Здесь позже можем обновлять UI
    }
}

// ----

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.yandex.practicum.playlistmaker.MyApplication
import ru.yandex.practicum.playlistmaker.domain.api.TrackSearchInteractor

class TrackViewModel(
    private val tracksInteractor: TrackSearchInteractor,
) : ViewModel() {
    // 1
    private var _loadingStateFlow = MutableStateFlow(true)

    // 2
    fun getLoadingStateFlow(): StateFlow<Boolean> = _loadingStateFlow.asStateFlow()

    companion object {
        // Factory из прошлого урока
        fun getViewModelFactory(): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val interactor = (this[APPLICATION_KEY] as MyApplication).provideTrackSearchInteractor()
                TrackViewModel(interactor)
            }
        }
    }
}

// ----

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import ru.yandex.practicum.playlistmaker.ui.theme.PlaylistmakerTheme
import ru.yandex.practicum.playlistmaker.ui.view_model.TrackViewModel

class TrackActivity : ComponentActivity() {
    private val viewModel by viewModels<TrackViewModel> { TrackViewModel.getViewModelFactory() }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistmakerTheme {
                // Выставим пока просто пустой Compose-экран
                EmptyScreen()
            }
        }
        lifecycleScope.launch {
            viewModel.getLoadingStateFlow().collect { isLoading ->
                onLoadingStateChanged(isLoading)
            }
        }
    }

    private fun onLoadingStateChanged(isLoading: Boolean) {
        // Обновляем видимость прогресс-бара
    }
}

@Composable
fun EmptyScreen() {
    Box(modifier = Modifier.fillMaxSize()) {
        // Пока пустой экран
    }
}

// ----

interface TracksRepository {
    fun searchTracks(expression: String): List<Track>
    suspend fun loadSomeData():List<Track>
}

// ----

class TrackSearchInteractorImpl(private val repository: TracksRepository) : TrackSearchInteractor {

    override fun searchTracks(expression: String): List<Track> {
        return repository.searchTracks(expression)
    }

    override suspend fun loadSomeData(): List<Track> {
        return repository.loadSomeData()
    }

}

// ----

interface TracksRepository {
    fun searchTracks(expression: String): List<Track>
    suspend fun loadSomeData():List<Track>
}
class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {

    override fun searchTracks(expression: String): List<Track> {
    // В этой функции ничего не изменилось
    ...
    }

    override suspend fun loadSomeData(): List<Track> {
        delay(5000L) // Задержка в 5 секунд
        return emptyList() // возврат результата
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
import ru.yandex.practicum.playlistmaker.domain.api.TrackSearchInteractor

class TrackViewModel(
    private val tracksInteractor: TrackSearchInteractor,
) : ViewModel() {
    private var _loadingStateFlow = MutableStateFlow(true)
    fun getLoadingStateFlow(): StateFlow<Boolean> = _loadingStateFlow.asStateFlow()

    init {
        viewModelScope.launch {
            val data = tracksInteractor.loadSomeData()
            // В будущем мы могли бы использовать реальные данные из data для отображения на экране
            _loadingStateFlow.value = false
        }
    }

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val interactor =
                    (this[APPLICATION_KEY] as MyApplication).provideTrackSearchInteractor()

                TrackViewModel(interactor)
            }
        }
    }
}

// ----

class TrackViewModel(
    private val tracksInteractor: TrackSearchInteractor,
) : ViewModel()

// ----

private val _loadingStateFlow = MutableStateFlow(true)
fun getLoadingStateFlow(): StateFlow<Boolean> = _loadingStateFlow.asStateFlow()

// ----

init {
    viewModelScope.launch {
        val data = tracksInteractor.loadSomeData()
        _loadingStateFlow.value = false
    }
}

// ----

val isLoading by viewModel.getLoadingStateFlow().collectAsState()

// ----

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.yandex.practicum.playlistmaker.ui.theme.PlaylistmakerTheme
import ru.yandex.practicum.playlistmaker.ui.view_model.TrackViewModel

class TrackActivity : ComponentActivity() {

    private val viewModel by viewModels<TrackViewModel> { TrackViewModel.getViewModelFactory() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PlaylistmakerTheme {
                LoadingScreen(viewModel)
            }
        }
    }
}

@Composable
fun LoadingScreen(viewModel: TrackViewModel) {
    val isLoading by viewModel.getLoadingStateFlow().collectAsState()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(48.dp)
            )
        } else {
            // Здесь потом будет контент (например, информация о треке)
        }
    }
}

// ----

Запуск TrackActivity
       ↓
Вызывается setContent { LoadingScreen(viewModel) }
       ↓
collectAsState() подписывается на StateFlow
       ↓
StateFlow = true → isLoading = true → показываем CircularProgressIndicator
       ↓
В ViewModel.init запускается loadSomeData() — задержка 5 секунд
       ↓
Через 5 секунд StateFlow = false
       ↓
collectAsState() получает новое значение → isLoading = false
       ↓
CircularProgressIndicator исчезает

// ----

Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
    if (isLoading) {
        CircularProgressIndicator(modifier = Modifier.size(48.dp))
    } else {
        TrackContent() // ← здесь позже будет отображаться информация о треке
    }
}
