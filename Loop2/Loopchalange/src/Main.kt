//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var number = 0
    val lastNumber = 20
    var evenNumberCount=0

    while(number <= lastNumber) {
        number++
        if(!evenNumbers(number)){
            continue
        }
        evenNumberCount++
        println("$number")
    }
    println("Total Even Number: $evenNumberCount")




}
fun evenNumbers(number:Int):Boolean{
    if(number % 2 == 0){
        return true
    }
    else{
        return false
    }
}