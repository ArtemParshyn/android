class SingletonWithLeak private constructor(private val context: Context) {

    companion object {

        private var ourInstance: SingletonWithLeak? = null

        fun getInstance(context: Context): SingletonWithLeak? {
            if (ourInstance == null) {
                ourInstance = SingletonWithLeak(context)
            }
            return ourInstance
        }
    }
}

// ----

class MyCustomApplication : Application() {
        // Вызывается при старте приложения, до того как инициализируются другие объекты
    override fun onCreate() {
        super.onCreate()
    }

        // Вызывается, когда конфигурация телефона изменена
    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
    }

        // Вызывается, когда заканчивается память в системе
    override fun onLowMemory() {
        super.onLowMemory()
    }
}

// ----

<application 
   android:name=".MyCustomApplication"
   android:icon="@drawable/icon" 
   android:label="@string/app_name" 
   ...>
