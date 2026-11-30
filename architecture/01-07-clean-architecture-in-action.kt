data class TrackDto(
    val id: Long,
    val trackName: String,
    val artistName: String,
    val trackTimeMillis: Long,
)

// ----

data class TracksSearchRequest(val expression: String)

// ----

open class BaseResponse() {
    var resultCode = 0
}

// ----

class TrackSearchResponse(val results: List<TrackDto>) : BaseResponse()

// ----

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}

// ----

class RetrofitNetworkClient : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return TrackSearchResponse(listOf())
    }
}

// ----

interface TracksRepository {
    fun searchTracks(expression: String): List<Track>
}

// ----

class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {

    override fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode == 200) { // успешный запрос
            return (response as TracksSearchResponse).results.map {
                val seconds = it.trackTimeMillis / 1000
                val minutes = seconds / 60
                val trackTime = "%02d".format(minutes) + ":" + "%02d".format(seconds - minutes * 60)
                Track(it.id, it.trackName, it.artistName, trackTime) }
        } else {
            return emptyList()
        }
    }
}

// ----

interface TrackSearchInteractor {
    fun searchTracks(expression: String): List<Track>
}

// ----

class TrackSearchInteractorImpl(private val repository: TracksRepository) : TrackSearchInteractor {

    override fun searchTracks(expression: String): List<Track> {
        return repository.searchTracks(expression)
    }
}

// ----

object Creator {
    private fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient())
    }

    fun provideTrackSearchInteractor(): TrackSearchInteractor {
        return TrackSearchInteractorImpl(getTracksRepository())
    }
}

// ----

.
├── Creator.kt
├── data
│   ├── NetworkClient.kt
│   ├── dto
│   │   ├── BaseResponse.kt
│   │   ├── TrackDto.kt
│   │   ├── TracksSearchRequest.kt
│   │   └── TracksSearchResponse.kt
│   └── network
│       ├── RetrofitNetworkClient.kt
│       └── TracksRepositoryImpl.kt
├── domain
│   ├── api
│   │   ├── TrackSearchInteractor.kt
│   │   └── TracksRepository.kt
│   ├── impl
│   │   └── TrackSearchInteractorImpl.kt
│   └── model
│       └── Track.kt
├── presentation
└── ui
    ├── MainActivity.kt
    ├── main
    │   └── MainScreen.kt
    ├── navigation
    │   └── PlaylistHost.kt
    ├── playlist
    ├── search
    │   └── SearchScreen.kt
    ├── setting
    │   └── SettingScreen.kt
    └── theme
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
