//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val name = arrayOf("Pikan", "Raju", "Shymal")
    val mixedArray = arrayOf<Any>(4,5,7,9, 'P', "Joy")
   /* name[0] = "Piku"
    println(name[0])
    println(name.size)*/
    //println(mixed[0])
    for (i in mixedArray) {
        if (i is Int) {
            println(i)
        }
    }

}