package codegen.box.`when`

fun box(): String {
    val arr = arrayOf(1)
    
    val result = when {
        arr contentEquals arrayOf(1) -> "Match"
        else -> "No Match"
    }
    
    if (result != "Match") return "Fail: expected 'Match', got '$result'"
    
    return "OK"
}
