package diagnostics.`when`

class Holder(var i: Int)

fun test(x: Any) {
   if (x is Holder) {
       var y = x
       y.i = 20
       
       when(x) {
           <!USELESS_IS_CHECK!>is Holder<!> -> println("Is holder")
           else -> println("Is not holder")
       }
   }
}
