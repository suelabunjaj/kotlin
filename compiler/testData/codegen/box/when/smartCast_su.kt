
package codegen.box.`when`

fun box(): String {
    data class Holder(val i: Int)
    
    val x: Any = Holder(10)
    
    val result = when (x) {
        is Holder -> "Holder: ${x.i}" // Smart cast x to Holder
        else -> "Unknown"
    }
    
    if (result != "Holder: 10") return "Fail: expected 'Holder: 10', got '$result'"
    
    return "OK"
}
