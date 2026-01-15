
package codegen.box.`when`

fun box(): String {
    var sideEffect = ""
    
    class WhenStatementPositive {
        fun match(x: Int) {
            when (x) {
                1 -> sideEffect = "One"
                2 -> sideEffect = "Two"
                else -> sideEffect = "Other"
            }
        }
    }
    
    val t = WhenStatementPositive()
    
    t.match(1)
    if (sideEffect != "One") return "Fail 1"
    
    t.match(2)
    if (sideEffect != "Two") return "Fail 2"
    
    t.match(3)
    if (sideEffect != "Other") return "Fail 3"
    
    return "OK"
}
