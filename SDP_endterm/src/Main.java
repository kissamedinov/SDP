fun main() {
    var name = "Sultan"
    var age =
    var year = 2
    var height = 178.5
    var isStudent = true;

    println(name + " " + age + " " + height + " " + isStudent)

    if (age < 18 ){
        println("You are child")
    }
    else if(age > 18 && age < 65){
        println("You are adult")
    }
    else {
        println("You are sen")
    }

    when {
        age in 0..5 -> println("You are toddler")
        age in 6..12 -> println("You are child")
        age in 13..17 -> println("You are teenager")
        age in 18..64 -> println("You are adult")
        age in 65..100 -> println("You are sen")
        else -> println("invalid age")

    }


    if ((age > 18 && isStudent) || isStudent) {
        println("You are adult student")
    }
    else {
        println("You are not adult student")
    }

    for(i in 1..10) {
        println(i)
    }



    var i=10
    while (i > 0) {
        println(i)
        i--
    }


    do {
        var a = readLine()!!.toInt()
        println(a)
    }while (a != 0)


    var a = readLine()!!.toInt()
    var b = readLine()!!.toInt()
    var operation = readLine()!!.toString()

    if(operation == "/" && b == 0) {
        return
    }

    when(operation) {
        "+" -> println(a + b)
        "-" -> println(a - b)
        "*" -> println(a * b)
        "/" -> println(a / b)
        else -> println("Invalid operation")
    }




}