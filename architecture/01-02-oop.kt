// Класс Task инкапсулирует данные задачи
data class Task(
    val id: Int,
    var title: String,
    var description: String,
    var isCompleted: Boolean = false
)

// ----

class TaskManager {
    private val tasks = mutableListOf<Task>()
    var nextId = 1

    // Добавление новой задачи
    fun addTask(title: String, description: String): Task {
        val task = Task(nextId++, title, description)
        tasks.add(task)
        return task
    }

    // Удаление задачи по ID
    fun removeTask(id: Int): Boolean {
        return tasks.removeIf { it.id == id }
    }

    // Обновление задачи по ID
    fun updateTask(id: Int, title: String, description: String, isCompleted: Boolean): Boolean {
        val task = tasks.find { it.id == id } ?: return false
        task.apply {
            this.title = title
            this.description = description
            this.isCompleted = isCompleted
        }
        return true
    }

    // Получение всех задач
    fun getAllTasks(): List<Task> {
        return tasks.toList()
    }

    // Получение задач по статусу
    fun getTasksByStatus(isCompleted: Boolean): List<Task> {
        return tasks.filter { it.isCompleted == isCompleted }
    }
}

// ----

class MainActivity : AppCompatActivity() {

    private lateinit var taskManager: TaskManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        taskManager = TaskManager()

        // Добавление тестовых задач
        taskManager.addTask("Buy groceries", "Milk, Bread, Cheese")
        taskManager.addTask("Call Mom", "Ask about her health")

        // Отображение всех задач
        val tasks = taskManager.getAllTasks()
        val taskText = tasks.joinToString(separator = "\n") { task ->
            "ID: ${task.id}, Title: ${task.title}, Description: ${task.description}, Completed: ${task.isCompleted}"
        }
        setContent {
            Text(taskText)
        }
    }
}

// ----

open class Task(
    val id: Int,
    var title: String,
    var description: String,
    var isCompleted: Boolean = false
) {
    open fun displayTaskDetails(): String {
        return "ID: $id, Title: $title, Description: $description, Completed: $isCompleted"
    }
}

// ----

class WorkTask(
    id: Int,
    title: String,
    description: String,
    isCompleted: Boolean = false,
    var deadline: String
) : Task(id, title, description, isCompleted) {

    override fun displayTaskDetails(): String {
        return super.displayTaskDetails() + ", Deadline: $deadline"
    }
}

// ----

class PersonalTask(
    id: Int,
    title: String,
    description: String,
    isCompleted: Boolean = false,
    var priority: String
) : Task(id, title, description, isCompleted) {

    override fun displayTaskDetails(): String {
        return super.displayTaskDetails() + ", Priority: $priority"
    }
}

// ----

class TaskManager {
    private val tasks = mutableListOf<Task>()
    var nextId = 1

    // Добавление новой задачи
    fun addTask(task: Task): Task {
        tasks.add(task)
        return task
    }

    // …

}

// ----

class MainActivity : AppCompatActivity() {

    private lateinit var taskManager: TaskManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        taskManager = TaskManager()

        // Добавление тестовых задач
        taskManager.addTask(WorkTask(taskManager.nextId++, "Finish report", "Complete the monthly report", false, "2024-05-31"))
        taskManager.addTask(PersonalTask(taskManager.nextId++, "Buy groceries", "Milk, Bread, Cheese", false, "High"))

        // Отображение всех задач
        val tasks = taskManager.getAllTasks()
        val taskText = tasks.joinToString(separator = "\n") { task ->
            task.displayTaskDetails()
        }
        setContent {
            Text(taskText)
        }
    }
}

// ----

interface Notifiable {
    fun notifyUser(): String
}

// ----

class WorkTask(
    id: Int,
    title: String,
    description: String,
    isCompleted: Boolean = false,
    var deadline: String
) : Task(id, title, description, isCompleted), Notifiable {

    override fun displayTaskDetails(): String {
        return super.displayTaskDetails() + ", Deadline: $deadline"
    }

    override fun notifyUser(): String {
        return "Reminder: Task $title is due by $deadline."
    }
}

// ----

class PersonalTask(
    id: Int,
    title: String,
    description: String,
    isCompleted: Boolean = false,
    var priority: String
) : Task(id, title, description, isCompleted), Notifiable {

    override fun displayTaskDetails(): String {
        return super.displayTaskDetails() + ", Priority: $priority"
    }

    override fun notifyUser(): String {
        return "Reminder: Personal task '$title' has priority $priority."
    }
}

// ----

class TaskManager {
    private val tasks = mutableListOf<Task>()
    var nextId = 1

    // …

    // Уведомление пользователей о задачах
    fun notifyUsers() {
        tasks.filterIsInstance<Notifiable>().forEach { notifiable ->
            println(notifiable.notifyUser())
        }
    }
}

// ----

class MainActivity : AppCompatActivity() {

    private lateinit var taskManager: TaskManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        taskManager = TaskManager()

        // Добавление тестовых задач
        taskManager.addTask(WorkTask(taskManager.nextId++, "Finish report", "Complete the monthly report", false, "2024-05-31"))
        taskManager.addTask(PersonalTask(taskManager.nextId++, "Buy groceries", "Milk, Bread, Cheese", false, "High"))

        // Уведомление пользователей о задачах
        taskManager.notifyUsers()
        
        // Отображение всех задач
        ...
    }
}

// ----

abstract class BaseTask(
    val id: Int,
    var title: String,
    var description: String,
    var isCompleted: Boolean = false
) {
    abstract fun displayTaskDetails(): String
    abstract fun notifyUser(): String
}

// ----

class WorkTask(
    id: Int,
    title: String,
    description: String,
    isCompleted: Boolean = false,
    var deadline: String
) : BaseTask(id, title, description, isCompleted) {

    override fun displayTaskDetails(): String {
        return "ID: $id, Title: $title, Description: $description, Completed: $isCompleted, Deadline: $deadline"
    }

    override fun notifyUser(): String {
        return "Reminder: Task $title is due by $deadline."
    }
}

// ----

class PersonalTask(
    id: Int,
    title: String,
    description: String,
    isCompleted: Boolean = false,
    var priority: String
) : BaseTask(id, title, description, isCompleted) {

    override fun displayTaskDetails(): String {
        return "ID: $id, Title: $title, Description: $description, Completed: $isCompleted, Priority: $priority"
    }

    override fun notifyUser(): String {
        return "Reminder: Personal task $title has priority $priority."
    }
}

// ----

class TaskManager {
    private val tasks = mutableListOf<BaseTask>()
    var nextId = 1

    // Добавление новой задачи
    fun addTask(task: BaseTask): BaseTask {
        tasks.add(task)
        return task
    }

    // Удаление задачи по ID
    fun removeTask(id: Int): Boolean {
        return tasks.removeIf { it.id == id }
    }

    // Обновление задачи по ID
    fun updateTask(id: Int, title: String, description: String, isCompleted: Boolean): Boolean {
        val task = tasks.find { it.id == id } ?: return false
        task.apply {
            this.title = title
            this.description = description
            this.isCompleted = isCompleted
        }
        return true
    }

    // Получение всех задач
    fun getAllTasks(): List<BaseTask> {
        return tasks.toList()
    }

    // Получение задач по статусу
    fun getTasksByStatus(isCompleted: Boolean): List<BaseTask> {
        return tasks.filter { it.isCompleted == isCompleted }
    }

    // Уведомление пользователей о задачах
    fun notifyUsers() {
        tasks.forEach { task ->
            println(task.notifyUser())
        }
    }
}
