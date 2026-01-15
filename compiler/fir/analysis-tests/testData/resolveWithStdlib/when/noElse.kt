package diagnostics.`when`

fun test(b: Int): String {
    val result = <!NO_ELSE_IN_WHEN!>when<!> (b) {
        1 -> "a == 1"
        2 -> "a == 2"
    }
    return result
}
