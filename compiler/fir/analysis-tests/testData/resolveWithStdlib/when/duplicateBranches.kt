package diagnostics.`when`

fun test(a: Int) {
    when (a) {
        1 -> println("one")
        <!DUPLICATE_LABEL_IN_WHEN!>1<!> -> println("again")
        else -> println("other")
    }
}
