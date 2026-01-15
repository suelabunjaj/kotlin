
package codegen.box.`when`

fun box(): String {
    val x = 1
    
    // Subject-less when must be exhaustive if used as an expression
    val result = when {
        x == 1 -> "One"
        x != 1 -> "Not One"
        else -> "Impossible" // Required for exhaustiveness check in some contexts, though boolean coverage might tricky
    }
    
    if (result != "One") return "Fail: expected 'One', got '$result'"
    
    return "OK"
}
