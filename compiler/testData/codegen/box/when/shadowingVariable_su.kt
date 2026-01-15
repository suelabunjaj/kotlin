
package codegen.box.`when`

fun box(): String {
    val a = 1
    
    fun match(x: Int): String {
        return when (val a = x) { // Shadows outer 'a'
             2 -> "Two: $a"
             else -> "Other: $a"
        }
    }
    
    val res1 = match(2)
    if (res1 != "Two: 2") return "Fail: expected 'Two: 2', got '$res1'"
    
    val res2 = match(3)
    if (res2 != "Other: 3") return "Fail: expected 'Other: 3', got '$res2'"
    
    // Verify outer 'a' is untouched
    if (a != 1) return "Fail: outer 'a' was modified"
    
    return "OK"
}
