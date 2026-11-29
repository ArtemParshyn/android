class BucketCountViewModel() {
    val count = MutableStateFlow(0)
    fun addProduct() {
        count.value = count.value + 1
    }

    fun deleteProduct() {
        if (count.value > 0) {
            count.value = count.value - 1
        }
    }
}

// ----

class BucketCountActivity : AppCompatActivity() {

    private var bucketCountViewModel = BucketCountViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val products by bucketCountViewModel.count.collectAsState()
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Button(onClick = { bucketCountViewModel.addProduct() }) {
                    Text("Добавить товар")
                }
                Spacer(Modifier.size(16.dp))
                Button(onClick = { bucketCountViewModel.deleteProduct() }) {
                    Text("Удалить товар")
                }
                Spacer(Modifier.size(16.dp))
                Text("Товаров в корзине $products ")
            }
        }
    }
}

// ----

class BucketCountActivity : AppCompatActivity() {

    private lateinit var bucketCountViewModel: BucketCountViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bucketCountViewModel = (applicationContext as MyApp).bucketCountViewModel
        setContent {
            val products by bucketCountViewModel.count.collectAsState()
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Button(onClick = { bucketCountViewModel.addProduct() }) {
                    Text("Добавить товар")
                }
                Spacer(Modifier.size(16.dp))
                Button(onClick = { bucketCountViewModel.deleteProduct() }) {
                    Text("Удалить товар")
                }
                Spacer(Modifier.size(16.dp))
                Text("Товаров в корзине $products ")
            }
        }
    }
}

class MyApp : Application() { // Не забудьте зарегистрировать класс MyApp в манифесте приложения.
    val bucketCountViewModel = BucketCountViewModel()
}

class BucketCountViewModel() {
    var count = MutableStateFlow(0)
    fun addProduct() {
        count.value = count.value + 1
    }

    fun deleteProduct() {
        if (count.value > 0) {
            count.value = count.value - 1
        }
    }
}

// ----

class Car {
    var engine: Engine? = null
    fun setEngine(engine: Engine) {
        this.engine = engine
    }
}

Class Engine

fun main() {
    val engine = Engine()
    val car = Car()
    car.setEngine(engine)
}

// ----

class Car {
    val engine = Engine()

    fun start(){
        engine.start()
    }
}

Class Engine

// ----

class EmailService {
    fun sendEmail()
}

class User {
    private val emailService = EmailService()

    fun sendWelcomeEmail()  {
        emailService.sendEmail()
    }
}

fun main() {
    val user = User()
    user.sendWelcomeEmail()
}

// ----

class Car(private val engine: Engine) {
     ...
}

Class Engine

fun main() {  
    val engine = Engine()
    val car = Car(engine)
}
