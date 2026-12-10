package mate.academy
fun main() {
    println(removeChars("book"))
    println(removeChars("house"))
    println(removeChars("us"))
}

fun removeChars(str: String): String {
    return str.drop(1).dropLast(1)
}
