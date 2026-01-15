
package codegen.box.`when`

fun box(): String {
    val a = 2
    val b = 2
    
    val result = when (a) {
        b -> "two"
        else -> "other"
    }
    
    if (result != "two") return "Fail: expected 'two', got '$result'"
    
    return "OK"
}
