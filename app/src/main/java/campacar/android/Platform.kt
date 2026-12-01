package campacar.android

interface Platform {
    val name: String
}

fun getPlatform(): Platform = object : Platform {
    override val name: String = "Android"
}
