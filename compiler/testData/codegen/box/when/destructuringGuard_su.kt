
package codegen.box.`when`

data class Result(val code: Int, val message: String)

fun box(): String {

    fun handleResult(res: Result): String {
        return when {
            res.code == 200 && res.message.length < 10 -> "Success (Short)"
            res.code == 200 -> "Success (Long: ${res.message})"
            res.code == 404 -> "Not Found"
            else -> "Error"
        }
    }

    if (handleResult(Result(200, "OK")) != "Success (Short)") return "Fail 1"
    if (handleResult(Result(200, "Operation complete")) != "Success (Long: Operation complete)") return "Fail 2"
    if (handleResult(Result(404, "Lost")) != "Not Found") return "Fail 3"
    
    return "OK"
}
