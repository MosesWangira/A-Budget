package ke.altruism.a_budget

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform