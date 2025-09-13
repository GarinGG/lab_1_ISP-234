import kotlin.math.cbrt

//const val PI = 3.1415
fun main(){
//    println("Hello world!")
//    println("Hello\n")
//    println("Kotlin")
//    println("fweifefguiegueguegurguegeuregeghehgheghrh78grehgergereyhgehyrgyhegerghegrgeyhugerygeygreygeygheyghegherghehrgheygheygughergeghyghgeughergegghgheghugrhyeghruegheygghhyrgehygehuge")
//    val city: String = "Volgograd"
//    println(city)
//    val number: Int = 2
//
//
//    val imya = "Alexey"
//    val god = 2007
//    var vozrast = 18
//
//    vozrast = 29
//
//    println(imya)
//    println(god)
//    println(vozrast)
    //zadanie 1
    val anime: String = "KRD"
    val bykva: Char = 'A'
    val pii: Float = 3.14f
    val wifrea: Char = '5'
    println(anime)
    println(bykva)
    println(pii)
    println(wifrea)
    // zadanie 3
    val radius = 5
    val c = pii*radius*radius
    println(c)
    // zad 4
    val name = readln()
    val vozrast = readln()
    println("$name, ваш возраст $vozrast лет")
    //zad 5
    val a = readln().toInt()
    val b = readln().toInt()
    println("$a + $b = ${a + b}\n$a-$b = ${a - b}\n$a * $b = ${a*b}")
    //zad 6
    val d = readln().toInt()
    println("${d/100 + d%100/10 + d % 10}")
    //zad 7
    println("разделитель - ")
    val razd = readln()
    val pe = readln()
    val dv = readln()
    val tr = readln()
    println("$pe $razd $dv $razd $tr")
    //zad 8
    val chislo = readln().toInt()
    println("$chislo ${chislo+1} ${chislo+2} ${chislo+3}")
    //zad 9
    val zad9 = readln().toInt()
    println("${zad9 % 10} ${zad9%100/10} ${zad9/100}")
    //zad10
    val zad10 = readln().toInt()
    println(zad10%1000/100)
    // praktika
    val nam = "Denis"
    val age = 18
    println("Hello")
    println("My name is $nam")
    println("My age is $age")
    val y = 10
    val h = 15
    val m = y + h + 8
    val str = m.toString()
    println(str)
    val numList = arrayOf(1, 2 ,3)
    var p = 0
    while (p<3){
        println("Item $p is ${numList[p]}")
        p=p+1

    // 9 hag
    val number: Double = 12.7
    val integerNumber: Int = number.toInt()
    println(integerNumber)
    // 10 hag

    }
}