
package codegen.box.`when`

sealed interface ExternalShape
class ExternalCircle : ExternalShape
class ExternalSquare : ExternalShape

fun processExternalShape(shape: ExternalShape): String =
    when (shape) {
        is ExternalCircle -> "External Circle"
        is ExternalSquare -> "External Square"
        // NO else branch needed
    }

fun box(): String {
    val circle = processExternalShape(ExternalCircle())
    if (circle != "External Circle") return "Fail 1"
    return "OK"
}