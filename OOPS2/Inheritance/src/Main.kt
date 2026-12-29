//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val car = Car("BMW","Red","S5")
    car.details()
    car.start()
    car.stop()


}
open class Vehicle(val name: String,val color: String){
   open fun start(){
        println("$name is staring")
    }
  open  fun stop(){
        println("$name is stopping")
    }
}
class Car(name: String, color: String,val engin : String) : Vehicle(name,color){


    override fun start() {
        super.start()

    }
    override fun stop() {
        super.stop()
    }
    fun details (){
        println("This is a $name and its color is $color and its engin is $engin")
    }
}