class University {
    private var students: MutableList<Student> = mutableListOf()
    fun enrolStudent(student: Student){
        students.add(student)
    }
    fun findStudentById(id:String): Student?{
        for(student in students){
            if(student.id == id){
                return student
            }
        }
        return null
    }
    fun findStudentsByName(name:String): MutableList<Student>{
        val foundStudents: MutableList<Student> = mutableListOf()
        for(student in students){
            if(student.name.contains(name)){
                foundStudents.add(student)
            }
        }
        return foundStudents
    }
}