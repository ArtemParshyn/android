class FirstFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = ComposeView(requireContext()).apply {
        val activity = requireActivity()
        ...
}

// ----

supportFragmentManager.commit {
    replace(FragmentB())
    addToBackStack()
}

// ----

interface SampleData {
    fun getNewsId(): Int?
}

// ----

class MainActivity : AppCompatActivity(), SampleData {
    private var newsId: Int? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        // Предположим мы хотим передать во фрагмент id новости = 1001
        newsId = 1001
        supportFragmentManager.beginTransaction()
            .add(R.id.fragmentContainerView, FirstFragment())
            .commit()
    }

    override fun getNewsId(): Int? {
        return newsId
    }
}

// ----

class FirstFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = ComposeView(requireContext()).apply {
        // Приводим родительскую активити к типу, определенному интерфейсом SampleData
        val activity = requireActivity() as SampleData
        // Теперь мы можем у родительской активити вызвать метод getNewsId()
        val newsId = activity.getNewsId()
        
        setContent {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Screen 1", fontSize = 32.sp)
                Text("Id новости: $newsId", fontSize = 32.sp)
                Spacer(Modifier.size(16.dp))
                Button(onClick = ::navigateToSecondFragment) {
                    Text("Перейти на втророй фрагмент")
                }
            }
        }
    }

    private fun navigateToSecondFragment() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerView, SecondFragment())
            .addToBackStack("first fragment") // добавим транзакцию в стек
            .commit()
    }
}

// ----

interface TransferData{
    fun transferBoolean(): Boolean
}
class ExampleActivity : AppCompatActivity(), TransferData {
    // ... реализация метода и создание фрагмента
    override fun transferBoolean(): Boolean = true
}

// ----

class ExampleFragment: Fragment() {
    override fun onCreateView(...) {
        // ...
        val activity = requireActivity() as TransferData
        val parameter = activity.transferBoolean()
        // ...
    }
}
