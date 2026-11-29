val activityManager = getSystemService (ACTIVITY_SERVICE) as ActivityManager
val memorySize:Int = activityManager.memoryClass // Размер кучи (heap size), доступный приложению
