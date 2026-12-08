fun main() {
    println("Enter Your Name")
    var name: String? = readln()
    println("Enter Your Roll Number")
    var rollno: Int = Integer.valueOf(readln())
    println("Enter Your Course")
    var course: String? = readln()
    println("Enter Your Percentage")
    var percentage: Int = Integer.valueOf(readln())

    println("Name = $name \n Roll No = $rollno \n Course = $course \n Percentage = $percentage")

    if (percentage >= 40)
        println("Pass")
    else
        println("Fail")
}