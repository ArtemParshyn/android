class Cat(private val sleeping: Sleeping) {
    init {
        sleeping.sleep()
    }

    // …

}

// ----

class Sleeping(private val cat: Cat) {
    init {
        cat.meow()
    }

    // …

}

// ----

data class Task(val id: Int, val title: String, var completed: Boolean)

// ----

class TaskNetworkClient {

    fun loadTasks(callback: (List<Task>) -> Unit) {
         // реализуем, когда научимся работать с сетью в 9 спринте
    }
}

// ----

class TaskManager(private val context: Context) {

    fun saveCompletedTasks(tasks: List<Task>) {
         // реализуем, когда научимся работать с локальным хранилищем данных в 10 спринте
    }
}

// ----

class TaskListActivity : AppCompatActivity() {
    private lateinit var taskNetworkClient: TaskNetworkClient
    private lateinit var taskManager: TaskManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        taskNetworkClient = TaskNetworkClient()
        taskManager = TaskManager(this)

        // Загрузка задач
        taskNetworkClient.loadTasks {
            // Сохранение выполненных задач
            taskManager.saveCompletedTasks(tasks)
                    
            // Сообщение пользователю о задачах
            val taskText = tasks.joinToString(separator = "\n") { task ->
                "ID: ${task.id}, Title: ${task.title}, Completed: ${task.completed}"
            }

            Toast.makeText(this@TaskListActivity, taskText, Toast.LENGTH_SHORT).show()
        }
    }
}

// ----

data class Task(val id: Int, val title: String, var completed: Boolean) {
    fun markAsCompleted() {
        completed = true
    }

    fun markAsIncomplete() {
        completed = false
    }
}

// ----

taskNetworkClient.loadTasks {
    // ...
}

// ----

taskManager.saveCompletedTasks(tasks)

// ----

class LoadTasksUseCase(
    private val taskNetworkClient: TaskNetworkClient,
    private val taskManager: TaskManager
) {
    fun execute(callback: (List<Task>) -> Unit) {
        taskNetworkClient.loadTasks { tasks ->
            callback(tasks)
            taskManager.saveCompletedTasks(tasks)
        }
    }
}

// ----

class TaskListActivity : AppCompatActivity() {
    private lateinit var loadTasksUseCase: LoadTasksUseCase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val taskNetworkClient = TaskNetworkClient()
        val taskManager = TaskManager(this)
        loadTasksUseCase = LoadTasksUseCase(taskNetworkClient, taskManager)

        loadTasksUseCase.execute { tasks ->
            val taskText = tasks.joinToString(separator = "\n") { task ->
                "ID: ${task.id}, Title: ${task.title}, Completed: ${task.completed}"
            }

            Toast.makeText(this@TaskListActivity, taskText, Toast.LENGTH_SHORT).show()
        }
    }
}

// ----

loadTasksUseCase.execute { tasks ->
    val taskText = tasks.joinToString(separator = "\n") { task ->
        "ID: ${task.id}, Title: ${task.title}, Completed: ${task.completed}"
    }

    Toast.makeText(this@TaskListActivity, taskText, Toast.LENGTH_SHORT).show()
}

// ----

entities/
   Task.kt
usecases/
   LoadTasksUseCase.kt
adapters/
   TaskListActivity.kt
drivers/
   TaskNetworkClient.kt
   TaskManager.kt

// ----

data class Task(...) {
    fun loadFromNetwork() { // ❌ Entities зависит от слоя Drivers!
        val client = TaskNetworkClient()
        client.loadTasks { ... }
    }
}

// ----

class LoadTasksUseCase(
    private val activity: TaskListActivity  // ❌ Use Cases зависит от внешнего слоя
) {
    fun execute() {
        activity.showLoading()
        // ...
    }
}
