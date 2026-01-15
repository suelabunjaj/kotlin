
package codegen.box.`when`

fun box(): String {
    val x = 10
    
    val result = when {
        x > 5 -> "Greater than 5"
        else -> "Less or equal"
    }
    
    if (result != "Greater than 5") return "Fail: expected 'Greater than 5', got '$result'"
    
    return "OK"
}
