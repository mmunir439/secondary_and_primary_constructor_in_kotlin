//primary constructore always called here by the seconday constructore.
//secondary constructore are calling to primary constructore
//primary constror has init body that executed when the contrucor is called here.
class Student(val name: String,var age: Int){
    init{
        println("my name is $name and i am $age old")
    }
    constructor(city: String): this("munir",22){
        println("i live in $city");
    }
    constructor(cgpa: Double): this("Muhammad Saad",21){
        println("i have cgpa $cgpa");
    }
}
fun main(){
    var s1=Student("Muzaffargarh")
    var s2=Student(3.15);
}