class SecondFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = ComposeView(requireContext()).apply {
        setContent {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Screen 2", fontSize = 32.sp)
                Spacer(Modifier.size(16.dp))
                Button(onClick = ::navigateToFirstFragment) {
                    Text("Перейти на первый фрагмент")
                }
            }
        }
    }

    private fun navigateToFirstFragment() {
        // в этот момент мы заменяем SecondFragment на FirstFragment, используя replace
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerView, FirstFragment())
            .commit()
    }
}

// ----

class FirstFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = ComposeView(requireContext()).apply {
        setContent {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Screen 1", fontSize = 32.sp)
                Spacer(Modifier.size(16.dp))
                Button(onClick = ::navigateToSecondFragment) {
                    Text("Перейти на второй фрагмент")
                }
            }
        }
    }

    private fun navigateToSecondFragment() {
        // в этот момент мы заменяем FirstFragment на SecondFragment используя replace
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerView, SecondFragment())
            .commit()
    }
}

// ----

private fun navigateToSecondFragment() {
    parentFragmentManager.beginTransaction()
        .replace(R.id.fragmentContainerView, SecondFragment())
        .addToBackStack("first fragment") // добавим транзакцию в стек
        .commit()
}

// ----

supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container_view, FragmentB())
                .addToBackStack("registration")?.commit()
