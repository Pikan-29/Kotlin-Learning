//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val stu1 = Student()
    stu1.name = "Pikan Das"
    stu1.age = 35
    stu1.roll = 29
    stu1.displayStudent()
}

class Student {
    var name = ""
    var age = 0
    var roll = 0

    fun displayStudent() {
        println("Name : $name")
        println("Age : $age")
        println("Roll: $roll")
    }
}