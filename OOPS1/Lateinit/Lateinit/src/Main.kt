import kotlin.properties.Delegates

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val user=User("Pikan","Das",35)
    user.roll="007"
    println("First name is ${user.firstName}")
    println("Last name is ${user.lastName}")
    println("Age is ${user.age}")
    println("Roll is ${user.roll}")

}
class User(
    var firstName: String,
    var lastName: String,
    var age: Int,
){
     lateinit var roll: String
}