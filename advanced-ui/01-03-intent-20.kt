val intent = Intent(this, SettingsActivity::class.java)

// ----

<activity
android:name=".MainActivity"
android:exported="true">
<intent-filter>
    <action android:name="android.intent.action.MAIN" />

    <category android:name="android.intent.category.LAUNCHER" />
</intent-filter>
</activity>

// ----

val message = "Привет, Android-разработка — это круто!"
val shareIntent = Intent(Intent.ACTION_SENDTO)
shareIntent.data = Uri.parse("mailto:")
shareIntent.putExtra(Intent.EXTRA_EMAIL, arrayOf("yourEmail@ya.ru"))
shareIntent.putExtra(Intent.EXTRA_TEXT, message)
startActivity(shareIntent)

// ----

val intent = getIntent()
val emails: Array<String>? = intent.getStringArrayExtra(Intent.EXTRA_EMAIL)
val message: String? = intent.getStringExtra(Intent.EXTRA_TEXT)

doSomeLogic(emails, message)
