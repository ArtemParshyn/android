class MyApplication : Application() {
          // логика 
}

// ----

val message = "Магистр Йода: Вопросов всегда больше, чем ответов."
println(message)

// ----

val locale: Locale = getLocale()
val message = when (locale) {
    is Locale.RU -> "Магистр Йода: Вопросов всегда больше, чем ответов."
    is Locale.EN -> "Master Yoda: Always more questions than answers there are."
}
println(message)

// ----

val message = getString(R.string.master_yoda_phrase)
println(message)

// ----

<resources>
    <string name="master_yoda_phrase">Master Yoda: Always more questions than answers there are.</string>
</resources>

// ----

<resources>
    <string name="master_yoda_phrase">Магистр Йода: Вопросов всегда больше, чем ответов.</string>
</resources>

// ----

val intent = Intent(this, SettingsActivity::class.java)
startActivity(intent)

// ----

val intent = Intent(action)
startActivity(intent)
