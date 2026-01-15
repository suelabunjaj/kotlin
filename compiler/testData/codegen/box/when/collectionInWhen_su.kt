
package codegen.box.`when`

fun box(): String {
    fun checkVowel(char: Char): Boolean {
        val vowels = listOf('a', 'e', 'i', 'o', 'u')
        return when (char.lowercaseChar()) {
            in vowels -> true
            else -> false
        }
    }

    if (!checkVowel('E')) return "Fail: expected 'E' to be vowel"
    if (checkVowel('k')) return "Fail: expected 'k' not to be vowel"

    return "OK"
}
