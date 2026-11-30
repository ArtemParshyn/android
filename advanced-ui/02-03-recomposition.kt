fun add(a: Int, b: Int): Int {
    return a + b
}

fun main() {
    val result = add(3, 5)  // 3 и 5 явно передаются в функцию add
    println(result)  // Вывод: 8
}

// ----

var a = 10
var b = 3

fun multiplyByGlobal(x: Int): Int {
    return a * b * x
}

fun main() {
    val result = multiplyByGlobal(5)  // a и b берутся из глобальной области видимости
    println(result)
}

// ----

class Item {
    var sale = 0.5F
    var price = 100

    fun purchase(count: Int): Int {
       if (price * sale <= count) {
            return count - (price * sale).toInt()
       } else {
            error("Недостаточно средств!")
       }
    }
}

// ----

@Composable
fun WaterTrackerApp() {
    var waterCount by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        HeaderField()
        Spacer(modifier = Modifier.height(48.dp))
        InformationField(waterCount)
        Spacer(modifier = Modifier.height(24.dp))
        ActionField(
            onClick = { waterCount += 250 }
        )
    }
}

@Composable
private fun HeaderField() {
    Text(
        text = "Трекер воды",
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF415f91)
    )
}

@Composable
private fun InformationField(
    waterCount: Int
) {
    Text(
        text = "$waterCount мл",
        fontSize = 44.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF565f71)
    )
}

@Composable
private fun ActionField(
    onClick: () -> Unit
) {
    Button(
      colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF415f91)),
      onClick = onClick
    ) {
        Text(
            text = "+250 мл",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFFFFFF)
        )
    }
}

// ----

var sale = 30

@Composable
private fun Sale() {
    Text(text = "Товар со скидкой: $sale%")
}

// ----

private fun MatchResult(firstScore: Int, secondScore: Int) {
    Text(text = "Результат матча - $firstScore:$secondScore")
}

// ----

@Composable
private fun Weather(): Text {
    return Text("Sunny")
}

// ----

@Composable
private fun Destination(address: String) {
    Text(text = "Направляйтесь по адресу $address")
}
