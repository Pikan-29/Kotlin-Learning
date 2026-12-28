//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val user = User("John Doe", 22)
    println("User Name: ${user.name} ")
    println("User Age: ${user.age} ")
    val user2 = User("Pikan")
    println("User Name: ${user2.name} ")
    println("User Age: ${user2.age} ")


}

class User(var name: String, var age: Int) {
    constructor(name: String) : this(name, 18)




}