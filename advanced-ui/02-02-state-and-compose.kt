class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WaterTrackerApp()
        }
    }
}

private val primaryColor = Color(0xFF415f91)

private val secondaryColor = Color(0xFF565f71)

private val buttonTextColor = Color(0xFFFFFFFF)

@Composable
fun WaterTrackerApp() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "0 мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            colors = ButtonDefaults.buttonColors(backgroundColor = primaryColor),
            onClick = { }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }
    }
}

// ----

private const val LOG_TAG = "WaterTrackerApp"

@Composable
fun WaterTrackerApp() {
    var waterCount = 0
    Log.i(LOG_TAG, "Вызов метода WaterTrackerApp")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
            onClick = { 
                waterCount += 250
                Log.i(LOG_TAG, "Новое значение waterCount после нажатия: $waterCount")
            }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }
    }
}

// ----

@Composable
fun WaterTrackerApp() {
    val waterCount = mutableStateOf(0)
    Log.i(LOG_TAG, "Рекомпозиция! Новое значение waterCount: ${waterCount.value}")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "${waterCount.value} мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
            onClick = { waterCount.value += 250 }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }
    }
}

// ----

Рекомпозиция! Новое значение waterCount: 0
Рекомпозиция! Новое значение waterCount: 0
Рекомпозиция! Новое значение waterCount: 0

// ----

@Composable
fun WaterTrackerApp() {
     val waterCount = remember {
         Log.i(LOG_TAG, "Инициализация переменной waterCount внутри remember")
         mutableStateOf(0)
     }
    Log.i(LOG_TAG, "Рекомпозиция! Новое значение waterCount: ${waterCount.value}")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "${waterCount.value} мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
            onClick = { waterCount.value += 250 }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ----

var waterCount by remember { mutableStateOf(0) }

// ----

@Composable
fun WaterTrackerApp() {
    var waterCount by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
            onClick = { waterCount += 250 }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }
    }
}

// ----

val textState = remember { mutableStateOf("View") }

Column {
    Text("Мне нравится ${textState.value}!")
    Button(
        onClick = { textState.value = "Compose" }
    ) {
        Text("Меняй!")
    }
}

// ----

var text by remember { mutableStateOf("View") }

Column {
    Text("Мне нравится $text!")
    Button(
        onClick = { text = "Compose" }
    ) {
        Text("Меняй!")
    }
}

// ----

var textState = remember { mutableStateOf("View") }

Column {
    Text("Мне нравится ${textState.value}!")
    Button(
        onClick = { textState = mutableStateOf("Compose") }
    ) {
        Text("Меняй!")
    }
}

// ----

var text = remember { "View" }

Column {
    Text("Мне нравится $text!")
    Button(
        onClick = { text = "Compose" }
    ) {
        Text("Меняй!")
    }
}

// ----

var text by mutableStateOf("View")

Column {
    Text("Мне нравится $text!")
    Button(
        onClick = { text = "Compose" }
    ) {
        Text("Меняй!")
    }
}

// ----

val text by remember { mutableStateOf("View") }

Column {
    Text("Мне нравится $text!")
    Button(
        onClick = { text = "Compose" }
    ) {
        Text("Меняй!")
    }
}

// ----

@Composable
fun WaterTrackerApp() {
    var waterCount by remember { mutableIntStateOf(0) }
    var streakDays by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            colors = ButtonDefaults.buttonColors(contentColor = primaryColor),
            onClick = { waterCount += 250 }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Button(
            colors = ButtonDefaults.buttonColors(contentColor = primaryColor),
            onClick = {
                if (waterCount >= 1500) {
                streakDays++
            } else {
                streakDays = 0
            }
                waterCount = 0
            }
        ) {
            Text(
                text = "Завершить день",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }

        Spacer(modifier = Modifier.height(36.dp))

        Text(
            text = "Дней подряд: $streakDays",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = secondaryColor
        )
    }
}
