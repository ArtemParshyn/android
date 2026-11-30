class ViewModel {

    val showProgress = mutableStateOf(true)
    val headerData = mutableStateOf<HeaderData>(HeaderData.Empty)
    val mainBlockData = mutableStateOf<MainBlockData>(MainBlockData.Empty)

    // ...

    fun loadData() {
        showProgress.value = true
        // ...
    }

    private fun onDataLoaded(data: Data) {
        showProgress.value = false
        headerData.value = data.headerData()
        mainBlockData.value = data.mainBlockData()
    }

    // ...
}
class SomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SomeScreen(viewModel)
        }
    }
}

@Composable
fun SomeScreen(viewModel: ViewModel) {
    if (viewModel.showProgress.value) {
        // .. нарисовать прогресс
    }

    Text(viewModel.headerData.value.title)
    // .. отображение остальных данных из ViewModel


    Button(content = { Text("Загрузить данные") }, onClick = { viewModel.loadData()})
}
