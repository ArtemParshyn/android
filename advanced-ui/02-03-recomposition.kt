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
