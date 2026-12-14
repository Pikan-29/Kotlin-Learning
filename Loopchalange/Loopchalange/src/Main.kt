//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

   /* var number = 1
    val lastNumber = 20
    var evenNumber = 0
    while (number <= lastNumber) {
        number++
        if (!isEven(number)) {
            continue
        }
        evenNumber++
        println(number)

    }
    println("Total even number =$evenNumber")*/
    var evenNumber = 0
    for (i in 1..100) {
        if((i % 2) != 0){
            continue
        }
        evenNumber++
        println(i)
    }
    println("Total even number : ${evenNumber}")
}

///*
//fun isEven(n: Int): Boolean {
//    if (n % 2 == 0) {
//        return true
//    } else {
//        return false
//    }
//}*/
