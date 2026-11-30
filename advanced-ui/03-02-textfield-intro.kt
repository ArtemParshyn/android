TextField(
    value = "Привет, я TextField",
    onValueChange = {  } // коллбэк, который вызывается при изменении текста в поле ввода 
)

// ----

var textField by remember { mutableStateOf("Это TextField") }

// ----

TextField(
    value = textField,
    onValueChange = { textField = it }
)

// ----

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var textField by remember { mutableStateOf("Это TextField") }
            TextField(
                value = textField,
                onValueChange = { textField = it }
            )
        }
    }
}

// ----

var textField by remember { mutableStateOf("Это OutlinedTextField") }
OutlinedTextField(
    value = textField,
    onValueChange = { textField = it }
)

// ----

val context = LocalContext.current
var myText by  remember { mutableStateOf("") }
TextField(
    value = myText,
    onValueChange = {
        Toast.makeText(context, "Текст изменен", Toast.LENGTH_SHORT).show()
    }
)

// ----

onValueChange = {
    Toast.makeText(context, "Текст изменен", Toast.LENGTH_SHORT).show()
    myText = it
}

// ----

@Composable
fun TextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    textStyle: TextStyle = LocalTextStyle.current,
    label: @Composable (() -> Unit)? = null,
    placeholder: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    prefix: @Composable (() -> Unit)? = null,
    suffix: @Composable (() -> Unit)? = null,
    supportingText: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = false,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1,
    interactionSource: MutableInteractionSource? = null,
    shape: Shape = TextFieldDefaults.shape,
    colors: TextFieldColors = TextFieldDefaults.colors()
) {
...
}

// ----

var textField by remember { mutableStateOf("") }
var error by remember { mutableStateOf(false) }

// ----

TextField(
    value = textField,
    onValueChange = {
        error = it.length > 10
        textField = it
    },
    placeholder = {Text("Имя пользователя")},
    isError = error,
    trailingIcon = {
        if (error) Icon(
            imageVector = Icons.Default.Clear,
            tint =  Color.Red,
            contentDescription = "Error"
        ) else Icon(
            imageVector = Icons.Default.Check,
            tint =  Color.Green,
            contentDescription = "Check"
        )
    }
)
