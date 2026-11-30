adb shell dumpsys activity activities

// ----

adb shell dumpsys activity activities | grep ActivityRecord{

// ----

mFocusedApp=ActivityRecord{77bacb7 u0 com.example.navexample/.Screen3Activity} t145}
        * ActivityRecord{77bacb7 u0 com.example.navexample/.Screen3Activity} t145}
        * ActivityRecord{f5b66b0 u0 com.example.navexample/.Screen2Activity} t145}
        * ActivityRecord{b524893 u0 com.example.navexample/.Screen1Activity} t145}

// ----

class Screen3Activity : ComponentActivity() {
    ... 
    // Код без изменений

    private fun backToPreviousScreen() {
        this.onBackPressedDispatcher.onBackPressed()
    }
    ...
}

// ----

class Screen3Activity : ComponentActivity() {
private val handler = Handler(Looper.getMainLooper()) // Handler для отправки задачи на выполнение с задержкой

private val callback = object : OnBackPressedCallback(true) { // callback для обработки нажатия на Back
    override fun handleOnBackPressed() {
        Toast.makeText(
            this@Screen3Activity,
            "Нажмите ещё раз, чтобы перейти на предыдущий экран",
            Toast.LENGTH_SHORT
        )
            .show()
        isEnabled = false // Отключаем callback
        handler.postDelayed({ // И через две секунды включаем его обратно
            isEnabled = true
        }, 2000L)
    }
}

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    onBackPressedDispatcher.addCallback(this, callback) // Добавляем созданный callback к Dispatcher
    enableEdgeToEdge()
    setContent {
    ...
    // Далее код без изменений

// ----

handler.postDelayed({
    isEnabled = true
}, 2000L)

// ----

private fun openScreen1() {
    val intent = Intent(this, Screen1Activity::class.java)
    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
    this.startActivity(intent)
}

// ----

Screen 1 ->; Screen 2 ->; Screen 3

// ----

private fun openScreen3() {
    val intent = Intent(this, Screen3Activity::class.java)
    intent.flags = Intent.FLAG_ACTIVITY_SINGLE_TOP
    this.startActivity(intent)
}

// ----

class Screen3Activity : ComponentActivity() {
    ...
    // Остальной код без изменений

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        Log.d("NAVEXAMPLE", "Экран 3 получил новый интент")
    }
}

// ----

<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application
        ...
        <activity
            android:name=".Screen3Activity"
            android:launchMode="singleTop" />

    </application>

// ----

private fun openScreen3() {
    val intent = Intent(this, Screen3Activity::class.java)
    this.startActivity(intent)
}

// ----

<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.Compose_navigation"
        tools:targetApi="31">
        <activity
            android:name=".Screen1Activity"
            android:launchMode="singleTask"
            android:exported="true"
            android:label="@string/app_name"
            android:theme="@style/Theme.Compose_navigation">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
        <activity android:name=".Screen2Activity" />
        <activity
            android:name=".Screen3Activity"
            android:launchMode="singleTop" />

    </application>

</manifest>

// ----

private fun openScreen1() {
    val intent = Intent(this, Screen1Activity::class.java)
    this.startActivity(intent)
}

// ----

override fun onNewIntent(intent: Intent) {
    super.onNewIntent(intent)
    Log.d("NAVEXAMPLE", "Screen 1 получил новый интент")
}

// ----

A --> B --> B --> C --> A --> B --> C --> B

// ----

val intent = Intent(this, ActivityA::class.java)
intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP

startActivity(intent)
