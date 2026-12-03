package Day_15;

class Student
{
    int studentId;
    String studentName;
    String course;
    double fees;

    Student(int studentId, String studentName, String course, double fees)
    {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.fees = fees;
    }

    @Override
    public String toString()
    {
        return "StudentId = "+studentId+" , StudentName = "+studentName+" , Enrolled Course = "+course+" , Fees = "+fees;
    }
}
