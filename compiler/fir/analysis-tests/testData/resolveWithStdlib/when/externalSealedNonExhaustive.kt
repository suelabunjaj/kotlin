package diagnostics.`when`

sealed interface ExternalShape
class ExternalCircle : ExternalShape
class ExternalSquare : ExternalShape
class ExternalTriangle : ExternalShape

fun processExternalShape(shape: ExternalShape): String =

<!NO_ELSE_IN_WHEN!>when<!> (shape) {
    is ExternalCircle -> "External Circle"
    is ExternalSquare -> "External Square"
}

