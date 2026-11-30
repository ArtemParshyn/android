data class Computer(
    val id: Int,
    val model: String,
    val processor: String,
    val ramSizeGB: Int
)

// ----

val computers = listOf(
    Computer(1,"IBM","I7",16),
    Computer(2,"IBM","I5",8),
    Computer(3,"IBM","I7",32),
    Computer(4,"HP","C5",16),
    Computer(5,"Lenovo","I7",32),
    Computer(6,"HP","C3",8),
    Computer(7,"EDELWEISS","I5",64),
    Computer(8,"EDELWEISS","I7",64),
    Computer(9,"HP","C7",32),
)

// ----

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                ComputerList(computers = computers)
            }
        }
    }
}

@Composable
fun ComputerList(computers: List<Computer>) { // Функция создания списка
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(computers.size) { index -> // получен текущий индекс элемента в списке computers
            ComputerItem(computers[index]) // Передаем текущий элемент для отображения
        }
    }
}

@Composable
fun ComputerItem(computer: Computer) { // Функция отображения данных одного элемента списка
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Model: ${computer.model}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Processor: ${computer.processor}")
            Text(text = "RAM: ${computer.ramSizeGB} GB")
        }
    }
}

// ----

@Composable
fun ComputerListRow(computers: List<Computer>) {
    LazyRow(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(count = computers.size) { index ->
            ComputerItem(computers[index])
        }
    }
}

// ----

class ExampleViewModel: ViewModel(){
    val listCountries = MutableStateFlow<List<String>>(listOf())
    ...
}

// ----

@Composable
fun ShowProductList(viewModel: ExampleViewModel){
    val products by viewModel.listCountries.collectAsState()
    Column {
        products.forEach { country ->
            Text(country)
        }
    }
}

// ----

val computersNew = listOf(
    Computer(10,"New","I7",16),
    Computer(11,"MC","I5",8),
    Computer(12,"MC","I7",32),
    Computer(13,"IBM","I7",32),
    Computer(1,"IBM","I7",16),
    Computer(2,"IBM","I5",8),
    Computer(3,"IBM","I7",32),
    Computer(4,"HP","C5",16),
    Computer(5,"Lenovo","I7",32),
    Computer(6,"HP","C3",8),
    Computer(7,"EDELWEISS","I5",64),
    Computer(8,"EDELWEISS","I7",64),
    Computer(9,"HP","C7",32),
)

// ----

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var computers by remember { mutableStateOf(
                computers
            )}
            MyApplicationTheme {
                Box (modifier = Modifier.fillMaxSize()) {
                    ComputerList(computers = computers)
                    Column(
                        modifier = Modifier.fillMaxSize().padding(bottom = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(modifier = Modifier.weight(1f))
                        Button(
                            onClick = { computers = computersNew }
                        ) {
                            Text("Получить обновление списка")
                        }
                    }
                }
            }
        }
    }
}

// ----

@Composable
fun ComputerList(computers: List<Computer>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            count = computers.size,
            key = { index -> computers[index].id }
        ) { index ->
            ComputerItem(computers[index])
        }
    }
}

// ----

val listState = rememberLazyListState() // Запоминаем состояние списка
val coroutineScope = rememberCoroutineScope() // Получаем скоуп корутины

// ----

@Composable
fun ComputerList(computers: List<Computer>, listState: LazyListState) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        state = listState,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            count = computers.size,
            key = { index -> computers[index].id }
        ) { index ->
            ComputerItem(computers[index])
        }
    }
}

// ----

Button(
    onClick = {
        coroutineScope.launch {
            listState.animateScrollToItem(0)
        }
    }
) {
    Text("В начало списка")
}

// ----

sealed interface ListItem {
    data class Header(val title: String) : ListItem
    data class Content(val text: String) : ListItem
}

// ----

val headersAndContent = listOf<ListItem>(
    ListItem.Header("Заголовок 1"),
    ListItem.Content("Элемент 1"),
    ListItem.Content("Элемент 2"),
    ListItem.Header("Заголовок 2"),
    ListItem.Content("Элемент 3")
)

// ----

@Composable
fun ShowHeader(item: ListItem.Header){
    // Отображение Header
}
@Composable
fun ShowContent(item: ListItem.Content){
    // Отображение Content
}

// ----

@Composable
fun ContentList(list: List<ListItem>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            count = list.size
        ) { index ->
            val item = list[index]
            when(item){
                is ListItem.Header -> ShowHeader(item)
                is ListItem.Content -> ShowContent(item)
            }
        }
    }
}

// ----

LazyVerticalGrid(
    columns = GridCells.Adaptive(minSize = 128.dp)
) {
    items(photos) { photo ->
        PhotoItem(photo)
    }
}

// ----

LazyVerticalGrid(
    columns = GridCells.Fixed(3)
) {
...
}
