
package codegen.box.`when`

fun box(): String {
    val x = 10
    

    val result = when (x) {
        in 1..10 -> if (x > 5) "Large in range" else "Small in range"
        else -> "Outside range"
    }
    
    if (result != "Large in range") return "Fail: expected 'Large in range', got '$result'"
    
    return "OK"
}
