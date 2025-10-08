fun main() {
    val id = 0
    var loop = true
    var students = arrayListOf<Student>()
    while (loop) {
        println("Enter Name: ")
        val name = readln()
        println("Enter Course: ")
        val course = readln()
        println("Enter Mark: ")
        val mark = readln().toDouble()
        println("Undergraduate or Masters?: ")
        val studentType = readln()
        if(studentType == "Masters") {
            val student = Masters(id.toString(), name, course)
            student.mark = mark
            students.add(student)
        }
        else if(studentType == "Undergraduate") {
            val student = Undergraduate(id.toString(), name, course)
            student.mark = mark
            students.add(student)
        }
        println("Any more? (Y/N) ")
        val anyMore = readln()
        if (anyMore == "N") {
            loop = false
        }
    }
    for (student in students) {
        println(student.toString())
    }
}