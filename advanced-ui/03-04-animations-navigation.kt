class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ColorAnimationExample()
        }
    }
}

@Composable
fun ColorAnimationExample() {
    var isClicked by remember { mutableStateOf(false) }
    val backgroundColor by animateColorAsState(
        targetValue = if (isClicked) Color.Red else Color.Blue
    )

    Box(
        modifier = Modifier
            .size(100.dp)
            .background(backgroundColor)
            .clickable { isClicked = !isClicked }
    )
}

// ----

val backgroundColor by animateColorAsState(
    targetValue = if (isClicked) Color.Red else Color.Blue,
    animationSpec = tween(durationMillis = 1000) // Длительность анимации 1000 миллисекунд
)

// ----

@Composable
fun TimedColorChangeAnimation() {
    // Список цветов для анимации
    val colors = listOf(Color.Red, Color.Green, Color.Blue, Color.Yellow)
    // Индекс текущего цвета
    var currentColorIndex by remember { mutableStateOf(0) }

    val backgroundColor = remember { Animatable(colors[currentColorIndex]) }

    // Используем LaunchedEffect для запуска анимации по таймеру
    LaunchedEffect(Unit) {
        while (true) {
            delay(2000) // Ждём 2 секунды
            currentColorIndex = (currentColorIndex + 1) % colors.size
            backgroundColor.animateTo(
                targetValue = colors[currentColorIndex],
                animationSpec = tween(durationMillis = 1000)
            )
        }
    }

    Box(
        modifier = Modifier
            .size(100.dp)
            .background(backgroundColor.value)
    )
}

// ----

@Composable
fun SizeAnimationExample() {
    var isClicked by remember { mutableStateOf(false) }
    val size by animateDpAsState(
        targetValue = if (isClicked) 200.dp else 100.dp
    )

    Box(
        modifier = Modifier
            .size(size)
            .background(Color.Green)
            .clickable { isClicked = !isClicked }
    )
}

// ----

@Composable
fun PositionAnimationExample() {
    var isClicked by remember { mutableStateOf(false) }
    val offset by animateIntOffsetAsState(
        targetValue = if (isClicked) IntOffset(100, 100) else IntOffset(0, 0), label = ""
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .offset { offset }
                .size(100.dp)
                .background(Color.Yellow)
                .clickable { isClicked = !isClicked }
        )
    }
}

// ----

@Composable
fun VisibilityAnimationExample() {
    var isVisible by remember { mutableStateOf(true) }

    AnimatedVisibility(
        visible = isVisible,
        enter = fadeIn(),
        exit = fadeOut()
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color.Yellow)
                .clickable { isVisible = false }
        )
    }
}

// ----

@Composable
fun AlphaAnimationExample() {
    var isClicked by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        targetValue = if (isClicked) 0f else 1f,
    )

    Box(
        modifier = Modifier
            .size(100.dp)
            .background(Color.Red.copy(alpha = alpha))
            .clickable { isClicked = !isClicked }
    )
}

// ----

dependencies {
    implementation "androidx.navigation:navigation-compose:2.9.0"
    implementation "com.google.code.gson:gson:2.13.2"
}

// ----

data class Track(
    val id: Long,
    val trackName: String,
    val artistName: String,
)

// ----

@Composable
fun MainScreen(
    navigateToSearch: () -> Unit
) {
    Column(
        modifier = Modifier
            .background(Color(0x37, 0x72, 0xE7))
            .fillMaxSize(),
    ) {
        Text(
            modifier = Modifier.padding(16.dp),
            text = "Playlists Maker",
            color = Color.White,
            fontSize = 22.sp
        )
        Spacer(modifier = Modifier.size(16.dp))
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background, shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MenuItem(
                title = "Search",
                imageVector = Icons.Default.Search,
                navigate = navigateToSearch
            )
        }
    }
}

@Composable
fun MenuItem(
    title: String, imageVector: ImageVector, navigate: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navigate() }, verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = imageVector, contentDescription = title, modifier = Modifier.size(24.dp)
        )
        Text(
            text = title, fontSize = 22.sp, modifier = Modifier.padding(start = 8.dp)
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )
        Icon(
            modifier = Modifier
                .size(24.dp)
                .padding(4.dp),
            imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
            contentDescription = "Arrow forward",
            tint = Color.Gray,
        )
    }
}

@Preview(showBackground = true, locale = "ru")
@Composable
fun MainScreenPreview() {
    MainScreen({})
}

// ----

@Composable
fun SearchScreen(navigateToDetails: (Track) -> Unit){
    val tracks = listOf<Track>(
        Track(1, "Yesterday (Remastered 2009)", "The Beatles"),
        Track(2, "Here Comes The Sun (Remastered...)", "The Beatles"),
        Track(3, "No Reply", "The Beatles"),
        Track(4, "Let It Be", "The Beatles"),
        Track(5, "Girl", "The Beatles"),
        Track(6, "Michelle", "The Beatles"),
        Track(7, "Eleanor Rigby", "The Beatles"),
        Track(8, "Come Together", "The Beatles")
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 48.dp)
    ) {
        Text(text = "Track List", fontSize = 24.sp)
        Spacer(Modifier.size(8.dp))

        for (track in tracks) {
            Text(
                text = track.trackName,
                modifier = Modifier
                    .clickable { navigateToDetails(track) }
                    .padding(8.dp),
            )
        }
    }
}
@Preview(showBackground = true, locale = "ru")
@Composable
fun SearchScreenPreview() {
    SearchScreen({})
}

// ----

@Composable
fun DetailsScreen(track: Track) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0x37, 0x72, 0xE7))
            .padding(16.dp)
    ) {
        // Заголовок
        Text(
            text = "Детали трека",
            color = Color.White,
            fontSize = 22.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Иконка трека (заглушка)
        Icon(
            painter = painterResource(id = android.R.drawable.ic_menu_gallery),
            contentDescription = "Track icon",
            modifier = Modifier.size(100.dp),
            tint = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Название трека
        Text(
            text = track.trackName,
            color = Color.White,
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Исполнитель
        Text(
            text = "Исполнитель: ${track.artistName}",
            color = Color.White,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 4.dp)
        )
    }
}
@Preview(showBackground = true, locale = "ru")
@Composable
fun DetailsScreenPreview() {
    val track = Track(1, "Yesterday (Remastered 2009)", "The Beatles")
    DetailsScreen(track = track)
}

// ----

@Composable
fun PlaylistHost(
    modifier: Modifier = Modifier,
    startDestination: String = "main",
    navController: NavHostController,
    gson: Gson,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = "main") {
            MainScreen(
                navigateToSearch = { navController.navigate("search") }
            )
        }

        composable(route = "search") {
            SearchScreen(
                navigateToDetails = { track ->
                    val trackJson = gson.toJson(track)
                    navController.navigate("details/$trackJson")
                }
            )
        }

        composable(
            route = "details/{trackJson}",
            arguments = listOf(navArgument("trackJson") { type = NavType.StringType })
        ) { backStackEntry ->
            val trackJson = backStackEntry.arguments?.getString("trackJson")
            val track = gson.fromJson(trackJson, Track::class.java)
            DetailsScreen(track = track)
        }
    }
}

// ----

MainScreen(
    navigateToSearch = { navController.navigate("search") }
)

// ----

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PlaylistHost(
                navController = rememberNavController(),
                gson = remember { Gson() },
                startDestination = "main",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

// ----

@Composable
fun SearchScreen(
    navigateToDetails: (Track) -> Unit,
    navController: NavHostController  // добавляем navController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 48.dp)
    ) {
        // Кастомная кнопка "Назад"
        IconButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Назад"
            )
        }
        
        Text(text = "Track List", fontSize = 24.sp)
        // ... остальной код
    }
}

// ----

composable(route = "search") {
    SearchScreen(
        navigateToDetails = { track ->
            val trackJson = gson.toJson(track)
            navController.navigate("details/$trackJson")
        },
        navController = navController  // передаём контроллер
    )
}

// ----

data class Track(
    val id: Long,
    val trackName: String,
    val artistName: String,
)

// ----

@Composable
fun TracksScreen(
    tracks: List<Track>,
    selectedTrack: Track?,
    onTrackSelected: (Track) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 48.dp)
    ) {
        Text(text = "Track List", fontSize = 24.sp)
        Spacer(Modifier.size(8.dp))

        for (track in tracks) {
            val isSelected = selectedTrack?.id == track.id

            Text(
                text = track.trackName,
                modifier = Modifier
                    .clickable { onTrackSelected(track) }
                    .background(
                        color = if (isSelected) Color.LightGray else Color.Transparent
                    )
                    .padding(8.dp),
                color = if (isSelected) Color.Blue else Color.Black
            )
        }
    }
}

// ----

@Composable
fun DetailsScreen(track: Track) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0x37, 0x72, 0xE7))
            .padding(16.dp)
    ) {
        // Заголовок
        Text(
            text = "Детали трека",
            color = Color.White,
            fontSize = 22.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Иконка трека (заглушка)
        Icon(
            painter = painterResource(id = android.R.drawable.ic_menu_gallery),
            contentDescription = "Track icon",
            modifier = Modifier.size(100.dp),
            tint = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Название трека
        Text(
            text = track.trackName,
            color = Color.White,
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Исполнитель
        Text(
            text = "Исполнитель: ${track.artistName}",
            color = Color.White,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 4.dp)
        )
    }
}

// ----

enum class Destination(val route: String) {
    TRACKS("tracks"),
    DETAILS("details")
}

// ----

@Composable
fun PlaylistHost(
    modifier: Modifier = Modifier,
    startDestination: String = Destination.TRACKS.name,
    navController: NavHostController,
    gson: Gson,
    tracks: List<Track>,
    selectedTrack: Track?,
    onTrackSelected: (Track) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = Destination.TRACKS.name) {
            TracksScreen(
                tracks = tracks,
                selectedTrack = selectedTrack,
                onTrackSelected = onTrackSelected
            )
        }
        composable(
            route = "${Destination.DETAILS.name}/{track}",
            arguments = listOf(navArgument("track") { type = NavType.StringType })
        ) { navBackStackEntry ->
            val trackJson = navBackStackEntry.arguments?.getString("track")
            val track = gson.fromJson(trackJson, Track::class.java)
            DetailsScreen(track)
        }
    }
}

// ----

@Composable
fun BottomNavigationBar(
    navController: NavController,
    selectedTrack: Track?,
    gson: Gson
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    BottomAppBar(
        containerColor = Color.Green
    ) {
        NavigationBar {
            NavigationBarItem(
                icon = { Icon(Icons.Default.List, contentDescription = "Tracks") },
                label = { Text("Tracks") },
                selected = currentRoute == Destination.TRACKS.route,
                onClick = { navController.navigate(Destination.TRACKS.route) }
            )
            NavigationBarItem(
                icon = { Icon(Icons.Default.Info, contentDescription = "Details") },
                label = { Text("Details") },
                selected = currentRoute?.startsWith(Destination.DETAILS.route) == true,
                onClick = {
                    selectedTrack?.let { track ->
                        val trackJson = gson.toJson(track)
                        navController.navigate("${Destination.DETAILS.route}/$trackJson")
                    }
                }
            )
        }
    }
}

// ----

@@Composable
fun MainScreen(gson: Gson, tracks: List<Track>) {
    val navController = rememberNavController()
    var selectedTrack by remember { mutableStateOf<Track?>(null) }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                navController = navController,
                selectedTrack = selectedTrack,
                gson = gson
            )
        }
    ) { innerPadding ->
        PlaylistHost(
            startDestination = "tracks",
            navController = navController,
            gson = gson,
            tracks = tracks,
            selectedTrack = selectedTrack,
            onTrackSelected = { selectedTrack = it },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

// ----

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val gson = Gson()
        val tracks = listOf(
            Track(1, trackName = "Звезда по имени Солнце", artistName = "группа Кино"),
            Track(2, trackName = "Плачу на техно", artistName = "CREAM SODA, XORR"),
            Track(3, trackName = "Astronaut In The Ocean", artistName = "Masked Wolf"),
        )
        setContent {
            MainScreen(gson = gson, tracks = tracks)
        }
    }
}

// ----

@Composable
fun Animation(isAnimated: Boolean) {
    val value by animateDpAsState(
        targetValue = if (isAnimated) 100.dp else 50.dp
    )
    Box(
        modifier = Modifier
            .size(value)
            .background(backgroundColor)
    )
}
