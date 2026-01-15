package codegen.box.`when`

fun box(): String {
    val x = 10
    
    val result = when (x) {
        in 1..20 -> {
            if (x > 5) "Matched guard" else "Failed guard"
        }
        else -> "No match"
    }
    
    if (result != "Matched guard") return "Fail: expected 'Matched guard', got '$result'"
    
    return "OK"
}
