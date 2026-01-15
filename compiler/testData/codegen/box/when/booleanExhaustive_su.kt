
package codegen.box.`when`

fun box(): String {
    val x = true
    val result = when (x) {
        true -> "true"
        false -> "false"
    }
    

    if (result != "true") return "Fail: expected 'true', got '$result'"
    
    val y = false
    val result2 = when (y) {
        true -> "true"
        false -> "false"
    }
    if (result2 != "false") return "Fail: expected 'false', got '$result2'"
    
    return "OK"
}
