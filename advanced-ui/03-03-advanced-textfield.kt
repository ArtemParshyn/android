var password by remember { mutableStateOf("") }
TextField(
    value = password,
    onValueChange = {
        password = it
    },
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
)

// ----

TextField(
    value = password,
    onValueChange = {
        password = it
    },
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
    visualTransformation = PasswordVisualTransformation()
)

// ----

var passwordVisibility by remember { mutableStateOf(false) }

// ----

dependencies {
    ...
    implementation("androidx.compose.material:material-icons-extended:1.7.8")
}

// ----

trailingIcon = {
    IconButton(onClick = {
        passwordVisibility = !passwordVisibility
    }) {
        Icon(
            imageVector = Icons.Filled.Lock,
            contentDescription = "Visibility Icon"
        )
    }
}

// ----

var password by remember { mutableStateOf("") }
var passwordVisibility by remember { mutableStateOf(false) }
TextField(
    value = password,
    onValueChange = {
        password = it
    },
    trailingIcon = {
        IconButton(onClick = {
            passwordVisibility = !passwordVisibility
        }) {
            Icon(
                imageVector = Icons.Filled.Lock,
                contentDescription = "Visibility Icon"
            )
        }
    },
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
    visualTransformation = if (passwordVisibility) {
        VisualTransformation.None
    } else {
        PasswordVisualTransformation()
    }
)

// ----

dependencies {
    ...
    implementation("androidx.compose.material:material-icons-extended:1.7.8")
}

// ----

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var password by remember { mutableStateOf("") }
            var passwordVisibility by remember { mutableStateOf(false) }

            TextField(
                value = password,
                onValueChange = {
                    password = it
                },
                trailingIcon = {
                    IconButton(onClick = {
                        passwordVisibility = !passwordVisibility
                    }) {
                        Icon(
                            imageVector = if (passwordVisibility) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                            contentDescription = "Показать/скрыть пароль"
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = if (passwordVisibility) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                }
            )
        }
    }
}

// ----

colors = TextFieldDefaults.colors(
    unfocusedContainerColor = Color(0xFF3F51B5),
    unfocusedTextColor = Color(0xff888888),
    focusedContainerColor = Color.White,
    focusedTextColor = Color(0xff222222),
    errorContainerColor = Color(0xFFF44336)
)

// ----

var password by remember { mutableStateOf("") }
var passwordVisibility by remember { mutableStateOf(false) }
var error by remember { mutableStateOf(false) }
OutlinedTextField(
    value = password,
    label = { Text("password") },
    onValueChange = {
        password = it
        error = it.length > 10
    },
    isError = error,
    trailingIcon = {
        IconButton(onClick = {
            passwordVisibility = !passwordVisibility
        }) {
            Icon(
                imageVector = Icons.Filled.Lock,
                contentDescription = "Visibility Icon"
            )
        }
    },
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
    visualTransformation = if (passwordVisibility) {
        VisualTransformation.None
    } else {
        PasswordVisualTransformation()
    },
    colors = TextFieldDefaults.colors(
        unfocusedContainerColor = Color(0xFF3F51B5),
        unfocusedTextColor = Color(0xff888888),
        focusedContainerColor = Color.White,
        focusedTextColor = Color(0xff222222),
        errorContainerColor = Color(0xFFF44336)
    )
)

// ----

OutlinedTextField(
    value = password,
    label = { if (error) Text("Error: password must not exceed 10 characters") else Text("Password") },
    onValueChange = {
        password = it
        error = it.length > 10
    },
    ... 
    shape = RoundedCornerShape(8.dp),
    ...
)

// ----

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var password by remember { mutableStateOf("") }
            var passwordVisibility by remember { mutableStateOf(false) }
            var error by remember { mutableStateOf(false) }

            OutlinedTextField(
                value = password,
                label = { if (error) Text("Error: password must not exceed 10 characters") else Text("Password") },
                onValueChange = {
                    password = it
                    error = it.length > 10
                },
                isError = error,
                trailingIcon = {
                    IconButton(onClick = {
                        passwordVisibility = !passwordVisibility
                    }) {
                        Icon(
                            imageVector = if (passwordVisibility) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                            contentDescription = "Toggle password visibility"
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = if (passwordVisibility) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFF3F51B5),
                    unfocusedTextColor = Color(0xff888888),
                    focusedContainerColor = Color.White,
                    focusedTextColor = Color(0xff222222),
                    errorContainerColor = Color(0xFFF44336)
                )
            )
        }
    }
}
