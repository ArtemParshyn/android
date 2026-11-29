fun add(a: Int, b: Int): Int {
    val result = a + b
    return result
}

// ----

var content: Int = 0

fun add(a: Int, b: Int) {
    content = a + b
}

// ----

fun writeFile(content: String, filename: String) {
      File(filename).writeText(content)
  }

// ----

data class Cart(
    val products: List<Product>
)

data class Product(
    val id: Int,
    val name: String
)

class CartViewModel(
    private val cartAnalytics: CartAnalytics
) : ViewModel() {

    val cartState = MutableStateFlow(Cart(emptyList()))

    fun addProduct(id: Int, name: String) {
        val product = Product(id, name)
        cartState.value = addProductToCart(cartState.value, product)
    }

    fun addProductToCart(cart: Cart, product: Product): Cart {
        return cart.copy(products = cart.products + product)
    }

    fun getCartSize(): Int {
        return cartState.value.products.size
    }

    fun onProductClicked(id: Int) {
        cartAnalytics.productClicked(id)
    }

}

// ----

@Composable
fun MyComposable(data: String) {
    LaunchedEffect(key1 = data) {
        // Выполняется, когда при рекомпозиции изменился аргумент key1
    }
}

// ----

@Composable
fun MyComposable(data: String) {
    LaunchedEffect(key1 = data) {
        // Имитация длительной асинхронной операции
        delay(1000)
        println("Загружены данные: $data")
    }
}

// ----

@Composable
fun MyComposable(data: String) {
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(key1 = data) {
        isLoading = true
        // Имитация загрузки данных
        delay(1000)
        println("Загружены данные: $data")
        isLoading = false
    }

    if (isLoading) {
        Text("Загрузка...")
    } else {
        Text("Данные загружены: $data")
    }
}

// ----

@Composable
    fun LoadColorButton(
        url: String,
        onClick: () -> Unit
    ) {
        var buttonColor by remember { mutableStateOf(Color.Gray) }

        LaunchedEffect(key1 = url) {
            buttonColor = fetchColorFromNetwork(url)
        }

        Button(
            modifier = Modifier
                .size(100.dp)
                .background(buttonColor),
            onClick = onClick
        ) {

        }
}

suspend fun fetchColorFromNetwork(url: String): Color {
    // Имитируем работу сети
    delay(2000)
    // Возвращаем случайный цвет для примера
    return Color(0xFF6200EE)
}

// ----

var buttonColor by remember { mutableStateOf(Color.Gray) }

// ----

LaunchedEffect(key1 = url) {
    buttonColor = fetchColorFromNetwork(url)
}

// ----

@Composable
    fun Quiz() {
        var state by remember { mutableIntStateOf(1) }

        LaunchedEffect(key1 = state < 3) {
            Log.i("Quiz", "Привет из LaunchedEffect! Текущее состояние: $state")
        }

        Button(onClick = { state++ }) {
            Text("$state")
        }
    }

// ----

Привет из LaunchedEffect! Текущее состояние: 1
Привет из LaunchedEffect! Текущее состояние: 3

// ----

Привет из LaunchedEffect! Текущее состояние: 1
Привет из LaunchedEffect! Текущее состояние: 2

// ----

Привет из LaunchedEffect! Текущее состояние: 3
