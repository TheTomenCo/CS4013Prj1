public class Result {

    // bringing in all the info needed
    private final String studentID;
    private final String moduleCode;
    private final int semester;
    private final int academicYear;
    private final int grade;

    // creates a new result record and stores it
    public Result(String studentID, String moduleCode, int semester,
                  int academicYear, int grade) {
        this.studentID = studentID;
        this.moduleCode = moduleCode;
        this.semester = semester;
        this.academicYear = academicYear;
        this.grade = grade;
    }


    // getter methods so other files can see these
    public String getStudentID() {
        return studentID;
    }
    public String getModuleCode() {
        return moduleCode;
    }
    public int getSemester() {
        return semester;
    }
    public int getAcademicYear() {
        return academicYear;
    }
    public int getGrade() {
        return grade;
    }
}
