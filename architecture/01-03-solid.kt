class UserProfileManager {

    fun getUserProfile(userId: String): UserProfile {
        // Получение профиля пользователя с сервера
    }

    fun saveUserProfileToCache(userProfile: UserProfile) {
        // Сохранение профиля пользователя в локальном хранилище
    }

    @Composable
    fun DisplayUserProfile(userProfile: UserProfile) {
        // Отображение данных профиля в пользовательском интерфейсе
        Text(userProfile.name)
    }
}

// ----

class UserProfileFetcher() {

    fun getUserProfile(userId: String): UserProfile {
         // ...
    }
}

// ----

class UserProfileCache(private val context: Context) {
    fun saveUserProfile(userProfile: UserProfile) {
         // ...
    }

    fun getUserProfile(): UserProfile? {
         // ...
    }
}

// ----

@Composable
fun DisplayUserProfile(userProfile: UserProfile) {
    // ...
}

// ----

class MainActivity : AppCompatActivity() {
    private lateinit var userProfileFetcher: UserProfileFetcher
    private lateinit var userProfileCache: UserProfileCache
    private lateinit var userProfileDisplayer: UserProfileDisplayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        userProfileFetcher = UserProfileFetcher()
        userProfileCache = UserProfileCache(this)

        val userId = "12345"
        try {
            val userProfile = userProfileFetcher.getUserProfile(userId)
            userProfileCache.saveUserProfile(userProfile)
            displayUserProfile(userProfile)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}

// ----

class DiscountCalculator {
    fun calculateDiscount(customerType: String, amount: Double): Double {
        return when (customerType) {
            "Regular" -> amount * 0.1
            "VIP" -> amount * 0.2
            else -> amount * 0.0
        }
    }
}

// ----

interface DiscountStrategy {
    fun calculateDiscount(amount: Double): Double
}

// ----

class RegularCustomerDiscount : DiscountStrategy {
    override fun calculateDiscount(amount: Double): Double {
        return amount * 0.1
    }
}

class VipCustomerDiscount : DiscountStrategy {
    override fun calculateDiscount(amount: Double): Double {
        return amount * 0.2
    }
}

class NoDiscount : DiscountStrategy {
    override fun calculateDiscount(amount: Double): Double {
        return amount
    }
}

// ----

class DiscountCalculator(private val discountStrategy: DiscountStrategy) {
    fun calculate(amount: Double): Double {
        return discountStrategy.calculateDiscount(amount)
    }
}

// ----

fun main() {
    val regularCustomerDiscount = RegularCustomerDiscount()
    val vipCustomerDiscount = VipCustomerDiscount()
    val noDiscount = NoDiscount()

    val calculator1 = DiscountCalculator(regularCustomerDiscount)
    println("Regular customer discount: ${calculator1.calculate(100.0)}") // 10.0

    val calculator2 = DiscountCalculator(vipCustomerDiscount)
    println("VIP customer discount: ${calculator2.calculate(100.0)}") // 20.0

    val calculator3 = DiscountCalculator(noDiscount)
    println("No discount: ${calculator3.calculate(100.0)}") // 100.0
}

// ----

open class Bird {
    open fun fly() {
        println("The bird is flying")
    }
}

class Sparrow : Bird() {
    override fun fly() {
        println("The sparrow is flying")
    }
}

class Penguin : Bird() {
    override fun fly() {
        // Пингвины не умеют летать, а значит, этот метод к ним применять нельзя
        throw UnsupportedOperationException("Penguins can't fly")
    }
}

// ----

open class Bird {
    open fun move() {
        println("The bird is moving")
    }
}

open class FlyingBird : Bird() {
    open fun fly() {
        println("The bird is flying")
    }
}

class Sparrow : FlyingBird() {
    override fun fly() {
        println("The sparrow is flying")
    }
}

class Penguin : Bird() {
    override fun move() {
        println("The penguin is waddling")
    }
}

// ----

fun main() {
    val birds: List<Bird> = listOf(Sparrow(), Penguin())

    for (bird in birds) {
        bird.move()
        if (bird is FlyingBird) {
            bird.fly()
        }
    }
}

// ----

interface Worker {
    fun work()
    fun eat()
}

class HumanWorker : Worker {
    override fun work() {
        println("Human is working")
    }

    override fun eat() {
        println("Human is eating")
    }
}

class RobotWorker : Worker {
    override fun work() {
        println("Robot is working")
    }

    override fun eat() {
        // Роботы не могут есть, а значит этот метод к ним не применим
        throw UnsupportedOperationException("Robots don't eat")
    }
}

// ----

interface Workable {
    fun work()
}

interface Eatable {
    fun eat()
}

class HumanWorker : Workable, Eatable {
    override fun work() {
        println("Human is working")
    }

    override fun eat() {
        println("Human is eating")
    }
}

class RobotWorker : Workable {
    override fun work() {
        println("Robot is working")
    }
}

// ----

fun main() {
    val workers: List<Workable> = listOf(HumanWorker(), RobotWorker())

    for (worker in workers) {
        worker.work()
    }

    val eaters: List<Eatable> = listOf(HumanWorker())

    for (eater in eaters) {
        eater.eat()
    }
}

// ----

class EmailService {
    fun sendEmail(message: String) {
        println("Sending email with message: $message")
    }
}

class OrderProcessor {
    private val emailService = EmailService()

    fun processOrder(orderId: String) {
        // Логика обработки заказа
        emailService.sendEmail("Order $orderId has been processed")
    }
}

// ----

interface NotificationService {
    fun sendNotification(message: String)
}

class EmailService : NotificationService {
    override fun sendNotification(message: String) {
        println("Sending email with message: $message")
    }
}

class SmsService : NotificationService {
    override fun sendNotification(message: String) {
        println("Sending SMS with message: $message")
    }
}

class OrderProcessor(private val notificationService: NotificationService) {
    fun processOrder(orderId: String) {
        // Логика обработки заказа
        notificationService.sendNotification("Order $orderId has been processed")
    }
}

// ----

fun main() {
    val emailService = EmailService()
    val orderProcessorWithEmail = OrderProcessor(emailService)
    orderProcessorWithEmail.processOrder("12345")

    val smsService = SmsService()
    val orderProcessorWithSms = OrderProcessor(smsService)
    orderProcessorWithSms.processOrder("67890")
}

// ----

interface NotificationService {
    fun sendNotification(message: String)
}

class EmailService : NotificationService {
    override fun sendNotification(message: String) {
        println("Sending email with message: $message")
    }
}

class SmsService : NotificationService {
    override fun sendNotification(message: String) {
        println("Sending SMS with message: $message")
    }
}

class OrderProcessor(private val notificationService: NotificationService) {
    fun processOrder(orderId: String) {
        // Логика обработки заказа
        notificationService.sendNotification("Order $orderId has been processed")
    }
}

// ----

interface Workable {
    fun work()
}

interface Eatable {
    fun eat()
}

class HumanWorker : Workable, Eatable {
    override fun work() {
        println("Human is working")
    }

    override fun eat() {
        println("Human is eating")
    }
}

class RobotWorker : Workable {
    override fun work() {
        println("Robot is working")
    }
}

// ----

open class Bird {
    open fun fly() {
        println("Bird is flying")
    }
}

class Sparrow : Bird() {
    override fun fly() {
        println("Sparrow is flying")
    }
}

class Ostrich : Bird() {
    override fun fly() {
        throw UnsupportedOperationException("Ostriches can't fly")
    }
}
