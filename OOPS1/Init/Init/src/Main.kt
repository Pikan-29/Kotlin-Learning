//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val user = User("Pikan Das",35)
    user.detailsUser()

}
class User(var name: String, var age: Int) {
    init {
        println("User $name is created")
    }
    fun detailsUser(){
        println("User Details ")
        println("User Name : $name")
        println("User Age : $age")
    }
}