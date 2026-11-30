class TaskManager(private val context: Context) {

    fun saveCompletedTasks(tasks: List<Task>) {
         // детали реализации сейчас не важны
    }

    fun getCompletedTaskIds(): List<Task> {
         // детали реализации сейчас не важны
    }
}

// ----

data class Task(val id: Int, val title: String, var completed: Boolean)

// ----

class LoadTasksUseCase(
    private val taskNetworkClient: TaskNetworkClient,
    private val taskManager: TaskManager
) {
    fun execute(callback: (List<Task>) -> Unit) {
        taskNetworkClient.loadTasks {
            callback(tasks)
            taskManager.saveCompletedTasks(tasks)
        }
    }
}

// ----

class LoadTasksUseCase(
    private val taskNetworkClient: TaskNetworkClient
) {
    fun execute(callback: (List<Task>) -> Unit) {
        taskNetworkClient.loadTasks {
            callback(tasks)
        }
    }
}

// ----

class SaveCompletedTasksUseCase(
    private val taskManager: TaskManager
) {
    fun execute(tasks: List<Task>) {
        taskManager.saveCompletedTasks(tasks)
    }
}

// ----

interface TasksInteractor {
    fun loadTasks(consumer: TasksConsumer)
    
    fun saveCompletedTasks(tasks: List<Task>)

    interface TasksConsumer {
        fun consume(tasks: List<Task>)
    }
}

// ----

class TasksInteractorImpl(
    private val taskNetworkClient: TaskNetworkClient,
    private val taskManager: TaskManager
) : TaskInteractor {

    override fun loadTasks(consumer: TasksInteractor.TasksConsumer) {
        taskNetworkClient.loadTasks {
            consumer.consume(tasks)
        }
    }

    override fun saveCompletedTasks(tasks: List<Task>) {
        taskManager.saveCompletedTasks(tasks)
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

        loadTasks()
    }

    private fun loadTasks() {
        loadTasksUseCase.execute { tasks ->
            val taskText = tasks.joinToString(separator = "\n") { task ->
                "ID: ${task.id}, Title: ${task.title}, Completed: ${task.completed}"
            }
    
            Toast.makeText(this@TaskListActivity, taskText, Toast.LENGTH_SHORT).show()
        }
    }
}

// ----

class TaskListActivity : AppCompatActivity() {
    private lateinit var tasksInteractor: TasksInteractor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val taskNetworkClient = TaskNetworkClient()
        val taskManager = TaskManager(this)
        tasksInteractor = TasksInteractorImpl(taskNetworkClient, taskManager)

        loadTasks()
    }

    private fun loadTasks() {
        tasksInteractor.loadTasks(object : TasksInteractor.TasksConsumer {
            override fun consume(tasks: List<Tasks>) {
                val taskText = tasks.joinToString(separator = "\n") { task ->
                    "ID: ${task.id}, Title: ${task.title}, Completed: ${task.completed}"
                }
        
                Toast.makeText(this@TaskListActivity, taskText, Toast.LENGTH_SHORT).show()
            }
        })
    }
}

// ----

data class TaskDto(
    val id: Int,
    val title: String,
    val completed: Boolean
)

// ----

class TaskNetworkClient {
    fun loadTasks(callback: (List<TaskDto>) -> Unit) {
        // ...
    }
}

// ----

class TaskManager(private val context: Context) {
    fun saveCompletedTasks(tasks: List<TaskDto>) {
        // детали реализации сейчас не важны
    }

    fun getCompletedTaskIds(): List<TaskDto> {
        // детали реализации сейчас не важны
    }
}

// ----

class LoadTasksUseCase(
    private val taskNetworkClient: TaskNetworkClient,
    private val taskManager: TaskManager
) {
    fun execute(callback: (List<Task>) -> Unit) {
        taskNetworkClient.loadTasks { taskDtos ->
            val tasks = taskDtos.map { Task(it.id, it.title, it.completed) }
            callback(tasks)
            
            taskManager.saveCompletedTasks(taskDtos)       
        }
    }
}

// ----

interface TaskRepository {
    fun getTasks(callback: (List<Task>) -> Unit)
}

// ----

class TaskRepositoryImpl(
    private val taskNetworkClient: TaskNetworkClient,
    private val taskManager: TaskManager
) : TaskRepository {
    override fun getTasks(callback: (List<Task>) -> Unit) {
        taskNetworkClient.loadTasks { taskDtos ->
            val tasks = taskDtos.map { Task(it.id, it.title, it.completed) }
            callback(tasks)
            taskManager.saveCompletedTasks(taskDtos)
        }
    }
}

// ----

class LoadTasksUseCase(private val taskRepository: TaskRepository) {
    fun execute(callback: (List<Task>) -> Unit) {
        taskRepository.getTasks(callback)
    }
}

// ----

class TaskListActivity : AppCompatActivity() {
    private lateinit var loadTasksUseCase: LoadTasksUseCase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val taskNetworkClient = TaskNetworkClient()
        val taskManager = TaskManager(this)
        val taskRepository = TaskRepositoryImpl(taskNetworkClient, taskManager)
        loadTasksUseCase = LoadTasksUseCase(taskRepository)

        //…
    }

    // …
}

// ----

object Creator {

    private fun getTaskNetworkClient(): TaskNetworkClient {
        return TaskNetworkClient()
    }

    private fun getTaskManager(context: Context): TaskManager {
        return TaskManager(context)
    }

    private fun getTaskRepository(context: Context): TaskRepository {
        return TaskRepositoryImpl(getTaskNetworkClient(), getTaskManager(context))
    }

    fun provideLoadTasksUseCase(context: Context): LoadTasksUseCase {
        return LoadTasksUseCase(getTaskRepository(context))
    }
}

// ----

class TaskListActivity : AppCompatActivity() {
    private lateinit var loadTasksUseCase: LoadTasksUseCase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        loadTasksUseCase = Creator.provideLoadTasksUseCase(this)

        loadTasks()
    }

    private fun loadTasks() {
        loadTasksUseCase.execute{ tasks ->
            val taskText = tasks.joinToString(separator = "\n") { task ->
                "ID: ${task.id}, Title: ${task.title}, Completed: ${task.completed}"
            }
    
            Toast.makeText(this@TaskListActivity, taskText, Toast.LENGTH_SHORT).show()

        }
    }
}
