fun main() {
    println("Enter First Number")
    var firstno: Int = Integer.valueOf(readln())
    println("Enter Second Number")
    var secondno: Int = Integer.valueOf(readln())

    println("1 + ")
    println("2 -  ")
    println("3 *  ")
    println("4 /  ")
    println("Enter your choice  ")
    var choice: Int = Integer.valueOf(readln());

    var ans = firstno + secondno

    if (choice == 1) {
        var ans = firstno + secondno
        println("$ans")
    } else if (choice == 2) {
        var ans = firstno - secondno
        println("$ans")
    } else if (choice == 3) {
        var ans = firstno * secondno
        println("$ans")
    } else {
        var ans = firstno / secondno
        println("$ans")
    }
}