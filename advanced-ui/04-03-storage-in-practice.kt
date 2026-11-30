class MainActivity : ComponentActivity() {
    private var defaultName = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column(modifier = Modifier.padding(16.dp)) {
                Spacer(Modifier.size(48.dp))
                var userName by remember { mutableStateOf(defaultName) }
                Spacer(Modifier.size(16.dp))
                OutlinedTextField(
                    value = userName,
                    onValueChange = {
                        userName = it
                    },
                    label = {Text("name")}
                )
            }
        }
    }
}

// ----

val a = 10
val bundle = Bundle()
bundle.putInt("KEY_A", a)

// ----

val restoreA = bundle.getInt("KEY_A")

// ----

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
        ...
        }
    }
    // В Kotlin для создания константной переменной мы используем companion object.
    // Ключ должен быть константным, чтобы мы точно знали, что он не изменится
    companion object {
        const val KEY_NAME = "KEY_NAME"
    }
}

// ----

class MainActivity : ComponentActivity() {
    private var defaultName = ""
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if(savedInstanceState != null){
            defaultName = savedInstanceState.getString(
                KEY_NAME,
                ""
            )
        }
        enableEdgeToEdge()
        setContent {
            Column(modifier = Modifier.padding(16.dp)) {
                Spacer(Modifier.size(48.dp))
                var userName by remember { mutableStateOf(defaultName) }
                Spacer(Modifier.size(16.dp))
                OutlinedTextField(
                    value = userName,
                    onValueChange = {
                        userName = it
                        defaultName = it
                    },
                    label = {Text("name")}
                )
            }
        }
    }
    
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(KEY_NAME, defaultName)
    }

    // В Kotlin для создания константной переменной мы используем companion object.
    // Ключ должен быть константным, чтобы мы точно знали, что он не изменится
    companion object {
        const val KEY_NAME = "KEY_NAME"
    }
}

// ----

class MainActivity : ComponentActivity() {
    private var defaultName = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column(modifier = Modifier.padding(16.dp)) {
                Spacer(Modifier.size(48.dp))
                var userName by remember { mutableStateOf(defaultName) }
                Spacer(Modifier.size(16.dp))
                OutlinedTextField(
                    value = userName,
                    onValueChange = {
                        userName = it
                        defaultName = it
                    },
                    label = { Text("name") }
                )
            }
        }
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        defaultName = savedInstanceState.getString(
            KEY_NAME,
            ""
        )
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(KEY_NAME, defaultName)
    }

    // В Kotlin для создания константной переменной мы используем companion object.
    // Ключ должен быть константным, чтобы мы точно знали, что он не изменится
    companion object {
        const val KEY_NAME = "KEY_NAME"
    }
}

// ----

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column(modifier = Modifier.padding(16.dp)) {
                Spacer(Modifier.size(48.dp))
                var userName by rememberSaveable { mutableStateOf("") }
                Spacer(Modifier.size(16.dp))
                OutlinedTextField(
                    value = userName,
                    onValueChange = {
                        userName = it
                    },
                    label = { Text("name") }
                )
            }
        }
    }
}

// ----

<activity android:name=".YourActivity"
    android:screenOrientation="portrait"/>
