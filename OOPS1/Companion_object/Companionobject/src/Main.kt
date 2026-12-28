//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val result =Calculator.sum(5,10)
    println(result)


}
class Calculator (){
    companion object{
        fun sum(a: Int, b: Int): Int {
            return a + b
        }
    }

}
