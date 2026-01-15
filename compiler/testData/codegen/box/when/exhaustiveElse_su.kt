
package codegen.box.`when`

fun box(): String {
    val a: Any = "String"
    
    val result1 = when (a) {
        is String -> "String"
        is Int -> "Int"
        else -> "unknown"
    }
    if (result1 != "String") return "Fail 1: expected 'String', got '$result1'"
    
    val b: Any = 1
    val result2 = when (b) {
        is String -> "String"
        is Int -> "Int"
        else -> "unknown"
    }
    if (result2 != "Int") return "Fail 2: expected 'Int', got '$result2'"
    
    return "OK"
}
