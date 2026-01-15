
package codegen.box.`when`

fun box(): String {
    val x = 1

    val result = when {
        x == 1 -> "One"
        else -> "Other"
    }
    
    if (result != "One") return "Fail: expected 'One', got '$result'"
    
    return "OK"
}
