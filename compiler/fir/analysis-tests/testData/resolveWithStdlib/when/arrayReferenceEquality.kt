
package diagnostics.`when`

fun test(arr: Array<Int>): String {
    return when (arr) {
        <!DANGEROUS_ARRAY_COMPARISON!>arrayOf(1)<!> -> "Match"
        else -> "No Match"
    }
}
