package diagnostics.`when`

fun test(b: Boolean?): String {
    return <!NO_ELSE_IN_WHEN!>when<!> (b) {
        true -> "True"
        false -> "False"
    }
}
