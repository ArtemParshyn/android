class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdvancedUITheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// ----

class Screen1Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdvancedUITheme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ScreenOne(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(innerPadding),
                        ::openScreen2
                    )
                }
            }
        }
    }

    private fun openScreen2() { // Функция навигации на Screen2Activity
        val intent = Intent(this, Screen2Activity::class.java)
        this.startActivity(intent)
    }
}

@Composable
fun ScreenOne( // Функция отображает название экрана и кнопку перехода на следующий экран
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Screen 1",
            textAlign = TextAlign.Center
        )
        Button(onClick = onClick) {
            Text("Перейти на второй экран")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Screen1ActivityPreview() {
    AdvancedUITheme() {
        ScreenOne() {}
    }
}

// ----

class Screen2Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdvancedUITheme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ScreenTwo(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(innerPadding),
                        ::openScreen3
                    )
                }
            }
        }
    }

    private fun openScreen3() {
        val intent = Intent(this, Screen3Activity::class.java)
        this.startActivity(intent)
    }
}

@Composable
fun ScreenTwo(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Screen 2",
            textAlign = TextAlign.Center
        )
        Button(onClick = onClick) {
            Text("Перейти на третий экран")
        }
    }
}

// ----

class Screen3Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdvancedUITheme(){
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ScreenThree(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(innerPadding),
                        ::openScreen1,
                        ::backToPreviousScreen,
                        ::openScreen3
                    )
                }
            }
        }
    }

    private fun openScreen1() {
        val intent = Intent(this, Screen1Activity::class.java)
        this.startActivity(intent)
    }

    private fun backToPreviousScreen() {
        //TODO("Пока не знаем, как реализовать")
    }

    private fun openScreen3() {
        val intent = Intent(this, Screen3Activity::class.java)
        this.startActivity(intent)
    }
}

@Composable
fun ScreenThree(
    modifier: Modifier = Modifier,
    navigateToScreen1: () -> Unit,
    navigateBack: () -> Unit,
    navigateToScreen3: () -> Unit,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Screen 3",
            textAlign = TextAlign.Center
        )
        Button(onClick = navigateToScreen1) {
            Text("Перейти на экран № 1")
        }
        Spacer(Modifier.size(16.dp))
        Button(onClick = navigateBack) {
            Text("Вернуться назад")
        }
        Button(onClick = navigateToScreen3) {
            Text("Перейти на экран № 3")
        }
    }
}

// ----

<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application
        android:allowBackup="true"
        ...
        <activity
            android:name=".Screen1Activity"
            android:exported="true"
            android:label="@string/app_name"
            android:theme="@style/Theme.Compose_navigation">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
        <activity android:name=".Screen2Activity"/>
        <activity android:name=".Screen3Activity"/>

    </application>

</manifest>
