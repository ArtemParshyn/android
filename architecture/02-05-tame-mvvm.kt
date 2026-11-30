class Computer {

    private val display = Display()

    fun show() {
        display.show()
    }
}

fun main() {
    val computer = Computer()
    computer.show()
}

class Display

// ----

class Computer(private val display: Display) {
    fun show() {
        display.show()
    }
}

fun main() {
    val display = Display()
    val computer = Computer(display)
    computer.show()
}

class Display

// ----

class Computer() {
    var display: Display? = null
    
    fun show() {
        display?.show()
    }
}

fun main() {
    val pc = Computer()
    pc.display = Display()
    pc.show()
}

class Display
