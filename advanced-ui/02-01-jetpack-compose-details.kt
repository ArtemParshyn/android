@Composable
fun ComposeFunction() {
    Row {
        Column {
            Text(text = "Hello,")
            Text(text = "Android")
        }
        Text(text = "!")
    }
}

// ----

@Composable
fun ComposeFunction(showHelloWord: Boolean) {
    Row {
        Column {
            if (showHelloWord) {
                Text(text = "Hello,")
            }
            Text(text = "Android")
        }
        Text(text = "!")
    }
}

// ----

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeFunction(showHelloWord = false)
        }
    }
}
