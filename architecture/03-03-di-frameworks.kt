[versions]
...
koinAndroid = "4.1.0"
...

[libraries]
...
koin-android = { module = "io.insert-koin:koin-android", version.ref = "koinAndroid" }
..

// ----

dependencies {
    ...
    implementation(libs.koin.android)
    ...
}

// ----

class MusicRepository(
    private val local: LocalDataSource,
    private val remote: RemoteDataSource,
) { ... }

// ----

import org.koin.dsl.module

val repositoryModule = module { 
    
}

// ----

import org.koin.dsl.module

val repositoryModule = module { 
    factory {
        MusicRepository()
    }
}

// ----

import org.koin.dsl.module

val repositoryModule = module { 
    single {
        MusicRepository()
    }
}

// ----

val repositoryModule = module {
    factory {
        MusicRepository(
            LocalDataSource(),
            RemoteDataSource()
        )
    }
}

// ----

val repositoryModule = module {
    factory {
        MusicRepository(get(), get())
    }

    single {
        LocalDataSource()
    }

    single {
        RemoteDataSource()
    }
}

// ----

factory {
    MusicRepository(get(), get())
}

// ----

single {
    RemoteDataSource(get())
}

// ----

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Функция, которая настраивает библиотеку Koin, нужно вызвать перед использованием
        startKoin {
            // Метод специального класса, переданного как this, для добавления контекста в граф
            androidContext(this@MyApplication)
            // Передаём все модули, чтобы их содержимое было передано в граф
            modules(repositoryModule)
        }
    }
}

// ----

val dataModule = module {
    single {
        LocalDataSource()
    }

    single {
        RemoteDataSource()
    }
}

// ----

val repositoryModule = module {
    factory {
        MusicRepository(get(), get())
    }
}

// ----

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            // Передаём все необходимые модули
            modules(repositoryModule, dataModule)
        }
    }
}

// ----

import org.koin.android.ext.android.inject

class MusicActivity: AppCompatActivity() {
    private val repository: MusicRepository by inject()
    
    ...
}

// ----

import org.koin.core.component.KoinComponent
import org.koin.android.ext.android.inject

object SomeSingleton: KoinComponent {
    
    private val someDependency: Dependency by inject()
    
    ...
}

// ----

import org.koin.core.component.KoinComponent
import org.koin.android.ext.android.inject

object SomeSingleton: KoinComponent {
    
    fun doSomething() {
        val dependency: Dependency = getKoin().get()
        ...
    }
}

// ----

interface MusicRepository {
    ...
}


class MusicRepositoryImpl: MusicRepository {
    ...
}

// ----

val repositoryModule = module {
    single {
        MusicRepositoryImpl(get(), get())
    }
}

// ----

val repositoryModule = module {
    // Указали, что создаём реализацию интерфейса MusicRepository
    single<MusicRepository> {
        MusicRepositoryImpl(get(), get())
    }
}

// ----

val repositoryModule = module {
    single {
        MusicRepositoryImpl(get(), get())
    } bind MusicRepository::class
}

// ----

interface MusicRepository
interface Player

class MusicRepositoryImpl: MusicRepository, Player

// ----

val repositoryModule = module {
    single {
        MusicRepositoryImpl(get(), get())
    } binds(arrayOf(MusicRepository::class, Player::class)) 
}

// ----

single<MusicRepository> {
    MusicRepositoryImpl(get(), get())
}

// ----

class MusicViewModel(
    private val repository: MusicRepository
): ViewModel() {
    ...
}

// ----

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel {
        MusicViewModel(get())
    }
}

// ----

import org.koin.androidx.viewmodel.ext.android.viewModel

class MusicActivity: AppCompatActivity() {
    private val viewModel: MusicViewModel by viewModel()
    
    ...
}

// ----

class MusicViewModel(
    // Добавили дополнительный аргумент
    private val currentTrackId: Int,
    private val repository: MusicRepository
): ViewModel() {
    ...
}

// ----

val viewModelModule = module {
    // Добавили аргумент, передачу которого ожидаем
    viewModel { (trackId: Int) ->
        MusicViewModel(trackId, get())
    }
}

// ----

val viewModelModule = module {
    viewModel { (trackId: Int, authorId: Int) ->;
        MusicViewModel(trackId, authorId, get())
    }
}

// ----

val viewModelModule = module {
    viewModel { params ->;
        MusicViewModel(params.get(), params.get(), get())
    }
}

// ----

import org.koin.core.parameter.parametersOf
import org.koin.androidx.viewmodel.ext.android.viewModel

class MusicActivity: AppCompatActivity() {

    private var trackId: Int = -1
    
    private val viewModel: MusicViewModel by viewModel {
        parametersOf(trackId)
    }
    
    ...
}

// ----

import org.koin.core.parameter.parametersOf
import org.koin.androidx.viewmodel.ext.android.viewModel

class MusicActivity: AppCompatActivity() {

    private var trackId: Int = -1
    private var authorId: Int = -1
    
    private val viewModel: MusicViewModel by viewModel {
        parametersOf(trackId, authorId)
    }
    
    ...
}

// ----

class Interactor(val repository: RemoteRepository) { ... }
class BaseCache(val preferences: PreferencesGetter) { ... }

class PreferencesGetter { ... }
class RemoteRepository(val preferences: PreferencesGetter) { ... }

// ----

val domainModule = module {
    factory {
        Log.i("TEST", "Interactor")
        Interactor(get())
    }
    
    single {
        Log.i("TEST", "BaseCache")
        BaseCache(get())
    }
}

val dataModule = module {
    
    factory {
        Log.i("TEST", "PreferencesGetter")
        PreferencesGetter()
    }
    
    single {
        Log.i("TEST", "RemoteRepository")
        RemoteRepository(get())
    }
    
}

// ----

fun someAction() {
    val interactor: Interactor = getKoin().get()
    val result = interactor.calculate()
    val cache: BaseCache = getKoin().get()
    cache.saveResult(result)

    getKoin().get&lt;Interactor&gt;().notifyResultSaved()
}
