
package codegen.box.`when`

fun box(): String {
    abstract class Shape
    class Circle : Shape()
    class Square : Shape()
    class Triangle : Shape()

    val s: Shape = Circle()


    val result = when (s) {
        is Circle -> "Circle"
        is Square -> "Square"
        is Triangle -> "Triangle"
        else -> "Unknown"
    }

    if (result != "Circle") return "Fail: expected 'Circle', got '$result'"

    return "OK"
}
