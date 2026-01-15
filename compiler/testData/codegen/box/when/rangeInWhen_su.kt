
package codegen.box.`when`

fun box(): String {
    fun checkTemperature(temp: Int): String = when (temp) {
        in -20..0 -> "Freezing"
        in 1..15 -> "Cool"
        in 16..30 -> "Warm"
        else -> "Extreme"
    }

    if (checkTemperature(25) != "Warm") return "Fail: expected 'Warm'"
    if (checkTemperature(-5) != "Freezing") return "Fail: expected 'Freezing'"
    if (checkTemperature(10) != "Cool") return "Fail: expected 'Cool'"
    if (checkTemperature(100) != "Extreme") return "Fail: expected 'Extreme'"

    return "OK"
}
