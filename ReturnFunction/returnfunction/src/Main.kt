//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val result = getReturn(100, 50)
    println(result)
}

fun getReturn(a: Int, b: Int): Int {
    val result = if (a > b) a else b
    return result
}