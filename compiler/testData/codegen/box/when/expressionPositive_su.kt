
package codegen.box.`when`

fun box(): String {
    class WhenExpressionPositive {
        fun match(x: Int): String {
            val y = when (x) {
                1 -> "One"
                2 -> "Two"
                else -> "Other"
            }
            return y
        }
    }
    
    val t = WhenExpressionPositive()
    if (t.match(1) != "One") return "Fail 1"
    if (t.match(2) != "Two") return "Fail 2"
    if (t.match(3) != "Other") return "Fail 3"
    
    return "OK"
}
