public class Student {
    private final String studentID;
    private final String name;
    private final String programme;


    // makes a student object and assigns all the students info to it
    public Student(String studentID, String name, String programme) {
        this.studentID = studentID;
        this.name = name;
        this.programme = programme;
    }

    // getter methods
    public String getStudentID() { return studentID; }
    public String getName() { return name; }
    public String getProgramme() { return programme; }
}
