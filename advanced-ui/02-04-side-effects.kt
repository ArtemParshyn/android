@Composable
fun MyButton() {
    Button(
        modifier = Modifier.background(color = Color.Red).padding(10.dp),
        onClick = { Log.d("Button", "Кнопка нажата") },
        content = { Text("Нажми меня") },
    )
}

// ----

@Composable
fun MyButton(onClickAction: () -> Unit) {
    Button(
        modifier = Modifier.background(color = Color.Red).padding(10.dp),
        onClick = onClickAction,
        content = { Text("Нажми меня") },
    )
}

// ----

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val onClickAction: ()-> Unit = { Log.d("Button", "Кнопка нажата") }
        setContent {
            MyButton(onClickAction = onClickAction )
        }
    }
}

// ----

@Composable
fun ClickableText() {
    Text(
            text = "Нажми меня",
            modifier = Modifier.clickable(onClick = { Log.d("ClickableText", "Нажали на текст") })
    )
}

// ----

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyScaffold() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Мой заголовок") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Действие */ }) {
                Icon(Icons.Default.Add, contentDescription = "Добавить")
            }
        }
    ) { paddingValues ->
        // Основное содержимое экрана (тут могут быть все ваши Composable-компоненты, используемые на экране)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Text("Привет, мир!")
            // Add other content here
        }
    }
}

// ----

@Composable
fun SimpleTextField() {
    var text by remember { mutableStateOf("") }

    TextField(
            value = text,
            onValueChange = { newText ->
                text = newText
            },
            label = { Text("Введите текст") }
    )
}

// ----

@Composable
fun SimpleTextField() {
    var text by remember { mutableStateOf("") }

    Column {
        TextField(
                value = text,
                onValueChange = { newText ->
                    text = newText
                },
                label = { Text("Введите текст") }
        )
        Text("Вы ввели: $text")
    }
}

// ----

class TextViewModel : ViewModel() {
    private val _text = MutableStateFlow("")
    val text: StateFlow<String> = _text.asStateFlow()

    fun onTextChanged(newText: String) {
        _text.value = newText
    }
}

// ----

@Composable
fun TextFieldWithViewModel(viewModel: TextViewModel) {
    val text = viewModel.text.collectAsState().value

    Column {
        TextField(
            value = text,
            onValueChange = { newText ->
                viewModel.onTextChanged(newText)
            },
            label = { Text("Введите текст") }
        )
        Text("Вы ввели: $text")
    }
}

// ----

onValueChange = { newText ->
    viewModel.onTextChanged(newText)
}

// ----

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<TextViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TextFieldWithViewModel(viewModel = viewModel)
        }
    }
}

// ----

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextFieldWithViewModel(viewModel: TextViewModel) {
    val text = viewModel.text.collectAsState().value
    val title = viewModel.title.collectAsState().value

    Scaffold(
        topBar = { TopAppBar(title = { Text(title) }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.updateTitle(text) }) {
                Icon(Icons.Default.Add, contentDescription = "Добавить")
            }
        }
    ) {
        TextField(
            modifier = Modifier.padding(it),
            value = text,
            onValueChange = { newText ->
                viewModel.onTextChanged(newText)
            },
            label = { Text("Введите текст") }
        )
    }
}

class TextViewModel : ViewModel() {
    private val _text = MutableStateFlow("")
    val text: StateFlow<String> = _text.asStateFlow()

    private val _title = MutableStateFlow("")
    val title: StateFlow<String> = _title.asStateFlow()

    fun onTextChanged(newText: String) {
        _text.value = newText
    }

    fun updateTitle(newTitle: String) {
        _title.value = newTitle
    }
}
