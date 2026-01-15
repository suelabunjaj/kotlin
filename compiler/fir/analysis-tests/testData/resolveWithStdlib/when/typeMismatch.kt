package diagnostics.`when`

fun test(a: Int) {
    when (a) {
        <!INCOMPATIBLE_TYPES!>"hello"<!> -> println("matches hello")
        else -> println("no match")
    }
}
