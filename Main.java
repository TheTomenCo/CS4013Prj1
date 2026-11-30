
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        String[] programmeName = {
                "Bachelors Of Computer Science",
                "Bachelors Of Accounting"
        };


        String[][] students = {
                {"250001", "Jane Doe"},
                {"250002", "Alice Liddle"},
                {"250003", "Tingle Burberry"},
                {"250004", "Bryan Hodukavich"}
        };

        for (String[] student : students) {
            System.out.println(student[0] + " - " + student[1]);
        }

        // Systems modules
        String[] systemsSemesterOne = {
                "Introduction to Programming",
                "Discrete Mathematics",
                "Representation and Modelling",
                "Foundations of Computer Science 1",
                "Fundamentals of Computer Organisation"
        };

        String[] systemsSemesterTwo = {
                "Games Modelling Design",
                "Computer Maths 2",
                "Software Development",
                "Foundations of Computer Science 2",
                "Computing System Organisation"
        };

        String[] systemsSemesterThree = {
                "Operating Systems",
                "Software Testing and Inspection",
                "Database Systems",
                "Object Oriented Development",
                "Software Requirements and Modelling "
        };

        // Accounting modules
        String[] accountingSemesterOne = {
                "Financial Information Analysis",
                "Corporate Finance",
                "Taxation Theory and Practice",
                "Finance",
                "Capital Taxation"
        };

        String[] studentProgrammes = {
                "Systems",
                "Accounting",
                "Systems",
                "Accounting"
        };

        String[][] modulesByStudent = addModules(
                students,
                studentProgrammes,
                systemsSemesterThree,
                accountingSemesterOne
        );

        recordModuleResults results = new recordModuleResults();

        String[][] recordedGrades = results.addGrades(
                students,
                modulesByStudent
        );
    }

    public static String[][] addModules(
            String[][] students,
            String[] studentProgrammes,
            String[] systemsSemesterThree,
            String[] accountingSemesterOne) {

        if (students == null || students.length == 0) {
            System.out.println("No students found.");
            return new String[0][];
        }

        if (studentProgrammes == null ||
                studentProgrammes.length < students.length) {

            System.out.println("Student programme information is incomplete.");
            return new String[0][];
        }

        String[][] modulesByStudent = new String[students.length][];

        for (int i = 0; i < students.length; i++) {

            if (students[i] == null || students[i].length < 2) {
                System.out.println("Invalid student record.");
                modulesByStudent[i] = new String[0];
                continue;
            }

            String studentID = students[i][0];
            String studentName = students[i][1];
            String program = studentProgrammes[i];

            String[] modules;

            if (program != null && program.equalsIgnoreCase("Systems")) {

                modules = Arrays.copyOf(
                        systemsSemesterThree,
                        systemsSemesterThree.length
                );

            } else if (program != null &&
                    program.equalsIgnoreCase("Accounting")) {

                modules = Arrays.copyOf(
                        accountingSemesterOne,
                        accountingSemesterOne.length
                );

            } else {
                System.out.println("No programme found for " + studentID);
                modulesByStudent[i] = new String[0];
                continue;
            }

            modulesByStudent[i] = modules;

        }

        return modulesByStudent;
    }
}


class recordModuleR {

        while (running) {

            // Jane Doe
            {"78", "72", "56", "45", "66"},

            // Alice Liddle
            {"24", "22", "79", "0", "98"},

            // Tingle Burberry
            {"89", "78", "90", "75", "76"},

            // Bryan Hodukavich
            {"45", "43", "36", "38", "35"}
    };

    public String[][] addGrades(
            String[][] students,
            String[][] modulesByStudent) {

        // Check that all required information exists
        if (students == null || modulesByStudent == null) {
            System.out.println("Student or module information is missing.");
            return new String[0][];
        }

        // Check that all arrays have the same number of entries
        if (students.length != modulesByStudent.length ||
                students.length != grades.length) {

            System.out.println("Student, module and grade records do not match.");
            return new String[0][];
        }

        // Make an array to store the grades
        String[][] recordedGrades = new String[students.length][];

        // Arrays to store individual student QCA and awards
        double[] studentQCA = new double[students.length];
        String[] studentAwards = new String[students.length];

        // Read each student
        for (int i = 0; i < students.length; i++) {

            // Check student information
            if (students[i] == null || students[i].length < 2) {
                System.out.println("Invalid student record.");
                recordedGrades[i] = new String[0];
                studentAwards[i] = "No award";
                continue;
            }

            String studentID = students[i][0];
            String studentName = students[i][1];

            System.out.println("\n--------------------------------");
            System.out.println("Student ID: " + studentID);
            System.out.println("Student Name: " + studentName);
            System.out.println("--------------------------------");

            // Get the modules
            String[] modules = modulesByStudent[i];

            // Get the grades
            String[] studentGrades = grades[i];

            // Check that the student has modules assigned
            if (modules == null || modules.length == 0) {
                System.out.println("No modules found for this student.");
                recordedGrades[i] = new String[0];
                studentAwards[i] = "No award";
                continue;
            }

            // Check that the number of modules matches the grades
            if (modules.length != studentGrades.length) {
                System.out.println("Module and grade records do not match.");
                recordedGrades[i] = new String[0];
                studentAwards[i] = "No award";
                continue;
            }

            // Make somewhere to store the grades
            recordedGrades[i] = new String[modules.length];

                    List<Result> selected = filterResults(
                            all, id, null, year);

            // Read the modules
            for (int j = 0; j < modules.length; j++) {

                System.out.println("\nModule: " + modules[j]);

                // Check if a grade exists
                if (studentGrades[j] != null) {

                    // Store the grade
                    recordedGrades[i][j] = studentGrades[j];

                    int grade = Integer.parseInt(studentGrades[j]);

                    System.out.println("Grade: " + recordedGrades[i][j] + "%");
                    System.out.println("Grade successfully recorded.");

                    // Check the grade and calculate QCA points

        while (!back) {

            System.out.println("\nFACULTY MENU");
            System.out.println("1. Look up student transcript");
            System.out.println("2. Submit/update module result");
            System.out.println("3. List modules");
            System.out.println("4. Logout");

            int choice = readInt("Select an option: ");

            switch (choice) {

                case 1: {
                    String id = readText("Student ID: ");
                    Student student = findStudent(id);

                    if (student == null) {
                        System.out.println("Student not found.");
                    } else {
                        transcriptManager.printTranscript(
                                student,
                                resultsManager.getAllResults(),
                                modules);
                    }

                case 2:
                    submitResult();
                    break;

                case 3:
                    for (Module module : modules.values()) {
                        System.out.println(
                                module.getModuleCode() + " - " +
                                        module.getModuleName() + " | " +
                                        module.getProgramme() + " | Semester " +
                                        module.getSemester() + " | " +
                                        module.getCredits() + " credits");
                    }
                    break;

                case 4:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // submitting results
    private static void submitResult() throws IOException {

        String studentID = readText("Student ID: ");
        Student student = findStudent(studentID);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        String moduleCode = readText("Module code: ").toUpperCase();
        Module module = modules.get(moduleCode);

        if (module == null) {
            System.out.println("Module not found.");
            return;
        }

        if (!module.getProgramme().equalsIgnoreCase(
                student.getProgramme())) {

            System.out.println(
                    "That module is not assigned to this student's programme.");
            return;
        }

        int semester = readInt("Semester: ");
        int year = readInt("Academic year: ");
        int grade = readInt("Grade (0-100): ");

        if (semester < 1 || semester > 3
                || grade < 0 || grade > 100) {

            System.out.println("Invalid semester or grade.");
            return;
        }

        resultsManager.submitResult(
                studentID, moduleCode, semester, year, grade);

        System.out.println("Result saved to results.csv.");
    }

    // department functionality to be added when the relevant classes are ready
    private static void departmentMenu() {

        System.out.println("\nDEPARTMENT MENU");
        System.out.println("Department functionality is not available yet.");
        System.out.println("Progression reports and exam board decisions "
                + "will be added later.");
    }

    // finds the student object based on their ID
    private static Student findStudent(String id) {

        for (Student student : students) {
            if (student.getStudentID().equalsIgnoreCase(id)) {
                return student;
            }
        }

        return null;
    }

            String award;

        System.out.print(prompt);
        return input.nextLine().trim();
    }

    // reads numerical input such as a grade
    private static int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);
            String value = input.nextLine().trim();

            try {
                return Integer.parseInt(value);

            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }

    // assigning modules to students
    // loads module assignments from modules.csv
    public static String[][] addModules(
            String[][] students,
            String[] studentProgrammes,
            String[] systemsSemesterThree,
            String[] accountingSemesterOne) {

        if (students == null || students.length == 0) {
            System.out.println("No students found.");
            return new String[0][];
        }

        if (studentProgrammes == null
                || studentProgrammes.length < students.length) {

        }

        // Generate individual student transcripts
        for (int i = 0; i < students.length; i++) {

            if (students[i] == null || students[i].length < 2) {
                continue;
            }

            System.out.println("\n========================================");
            System.out.println("             STUDENT TRANSCRIPT");
            System.out.println("========================================");

            System.out.println("Student Name: " + students[i][1]);
            System.out.println("Student ID: " + students[i][0]);

            System.out.println("----------------------------------------");
            System.out.println("                  GRADES");
            System.out.println("----------------------------------------");

            if (recordedGrades[i] != null) {

                for (int j = 0; j < modulesByStudent[i].length; j++) {

                    System.out.println("Module: " + modulesByStudent[i][j]);
                    System.out.println("Grade: " + recordedGrades[i][j] + "%");
                    System.out.println();
                }
            }

            System.out.println("----------------------------------------");
            System.out.println("Overall QCA: " + studentQCA[i]);
            System.out.println("Award: " + studentAwards[i]);
            System.out.println("========================================");
        }

        // Return the recorded grades
        return recordedGrades;
    }
}
