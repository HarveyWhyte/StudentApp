fun main() {
    val university = University()
    var id = 0
    var loop = true
    while (loop) {
        print("1. Add a student\n"
            + "2. Search for student by ID\n"
            + "3. Search for student by name\n"
            + "4. Quit\n")
        val choice = readln()
        when (choice) {
            "1" -> {
                println("Enter Name: ")
                val name = readln()
                println("Enter Course: ")
                val course = readln()
                println("Enter Mark: ")
                val mark = readln().toDouble()
                println("undergraduate or masters?: ")
                val studentType = readln()
                when (studentType) {
                    "masters" -> {
                        val student = Masters(id.toString(), name, course)
                        student.mark = mark
                        university.enrolStudent(student)
                        id += 1
                    }
                    "undergraduate" -> {
                        val student = Undergraduate(id.toString(), name, course)
                        student.mark = mark
                        university.enrolStudent(student)
                        id += 1
                    }
                    else -> {
                        println("Invalid student type")
                    }
                }
            }
            "2" -> {
                println("Enter ID: ")
                val id = readln()
                val foundStudent = university.findStudentById(id)
                if (foundStudent != null) {
                    println("Found Student: " + foundStudent.toString())
                }
                else{
                    println("Student not found")
                }
            }
            "3" -> {
                println("Enter name: ")
                val name = readln()
                val foundStudents = university.findStudentsByName(name)
                if (foundStudents.size > 0) {
                    for(student in foundStudents){
                        println("Found Student: " + student.toString())
                    }
                }
                else{
                    println("No Students found")
                }
            }
            "4" -> {
                loop = false
            }
            else -> {
                println("Invalid choice")
            }
        }
    }
}