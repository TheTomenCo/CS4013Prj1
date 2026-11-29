import java.io.IOException;
import java.util.*;

public class Main {

    private static final Scanner input = new Scanner(System.in);

    private static final List<Student> students = new ArrayList<>();
    private static final Map<String, Module> modules = new LinkedHashMap<>();

    private static ResultsManager resultsManager;

    private static final TranscriptManager transcriptManager =
            new TranscriptManager();

    private static final QCACalculator qcaCalculator =
            new QCACalculator();

    // To be added once the relevant code is available.
    // private static final ProgressionManager progressionManager =
    //         new ProgressionManager();
    //
    // private static final ExamBoard examBoard = new ExamBoard();

    // adding the csv manager
    public static void main(String[] args) {
        try {
            CSVManager.initialiseFiles();
            loadStudents();
            loadModules();

            resultsManager = new ResultsManager();

            mainMenu();

        } catch (IOException e) {
            System.out.println("Could not load application data: "
                    + e.getMessage());
        }
    }

    // loading the students in
    private static void loadStudents() throws IOException {
        students.clear();

        for (String[] row : CSVManager.read("students.csv")) {
            if (row.length >= 3) {
                students.add(new Student(row[0], row[1], row[2]));
            }
        }
    }

    // loading the modules in
    private static void loadModules() throws IOException {
        modules.clear();

        for (String[] row : CSVManager.read("modules.csv")) {
            if (row.length >= 5) {
                try {
                    Module module = new Module(
                            row[0],
                            row[1],
                            row[2],
                            Integer.parseInt(row[3]),
                            Integer.parseInt(row[4])
                    );

                    modules.put(module.getModuleCode(), module);

                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid module row.");
                }
            }
        }
    }

    // converts the module map into a list for the QCA calculator
    private static List<Module> getModuleList() {
        return new ArrayList<>(modules.values());
    }

    // filters results for a particular student, semester and academic year
    private static List<Result> filterResults(
            List<Result> allResults,
            String studentID,
            Integer semester,
            Integer academicYear) {

        List<Result> filteredResults = new ArrayList<>();

        for (Result result : allResults) {

            boolean matchesStudent = result.getStudentID()
                    .equalsIgnoreCase(studentID);

            boolean matchesSemester = semester == null
                    || result.getSemester() == semester;

            boolean matchesYear = academicYear == null
                    || result.getAcademicYear() == academicYear;

            if (matchesStudent && matchesSemester && matchesYear) {
                filteredResults.add(result);
            }
        }

        return filteredResults;
    }

    // formatting what you see for the system
    private static void mainMenu() throws IOException {

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Student");
            System.out.println("2. Faculty");
            System.out.println("3. Department");
            System.out.println("4. Exit");

            int choice = readInt("Select an option: ");

            switch (choice) {
                case 1:
                    studentMenu();
                    break;

                case 2:
                    facultyMenu();
                    break;

                case 3:
                    departmentMenu();
                    break;

                case 4:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        System.out.println("Application closed.");
    }

    // picking which student you're viewing
    private static void studentMenu() {

        String id = readText("Enter your student ID: ");
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        boolean back = false;

        while (!back) {

            System.out.println("\nSTUDENT MENU - " + student.getName());
            System.out.println("1. View transcript");
            System.out.println("2. View semester QCA");
            System.out.println("3. View yearly QCA");
            System.out.println("4. View programme QCA");
            System.out.println("5. Logout");

            int choice = readInt("Select an option: ");

            List<Result> all = resultsManager.getAllResults();
            List<Module> moduleList = getModuleList();

            switch (choice) {

                case 1:
                    transcriptManager.printTranscript(
                            student, all, modules);
                    break;

                case 2: {
                    int year = readInt("Academic year (e.g. 2026): ");
                    int semester = readInt("Semester number: ");

                    List<Result> selected = filterResults(
                            all, id, semester, year);

                    System.out.printf("Semester QCA: %.2f%n",
                            qcaCalculator.calculateQCA(
                                    selected, moduleList));
                    break;
                }

                case 3: {
                    int year = readInt("Academic year (e.g. 2026): ");

                    List<Result> selected = filterResults(
                            all, id, null, year);

                    System.out.printf("Yearly QCA: %.2f%n",
                            qcaCalculator.calculateQCA(
                                    selected, moduleList));
                    break;
                }

                case 4: {
                    List<Result> selected = filterResults(
                            all, id, null, null);

                    System.out.printf(
                            "Programme QCA (recorded results): %.2f%n",
                            qcaCalculator.calculateQCA(
                                    selected, moduleList));
                    break;
                }

                case 5:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // formatting what the staff can see
    private static void facultyMenu() throws IOException {

        boolean back = false;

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
                    break;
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

    // asks the user for information like student ID
    private static String readText(String prompt) {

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
        }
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

            System.out.println(
                    "Student programme information is incomplete.");

            return new String[0][];
        }

        String[][] modulesByStudent = new String[students.length][];

        for (int i = 0; i < students.length; i++) {

            if (students[i] == null || students[i].length < 2) {
                System.out.println("Invalid student record.");
                modulesByStudent[i] = new String[0];
                continue;
            }

            String program = studentProgrammes[i];

            if (program != null
                    && program.equalsIgnoreCase("Systems")) {

                modulesByStudent[i] = Arrays.copyOf(
                        systemsSemesterThree,
                        systemsSemesterThree.length);

            } else if (program != null
                    && program.equalsIgnoreCase("Accounting")) {

                modulesByStudent[i] = Arrays.copyOf(
                        accountingSemesterOne,
                        accountingSemesterOne.length);

            } else {

                System.out.println(
                        "No programme found for " + students[i][0]);

                modulesByStudent[i] = new String[0];
            }
        }

        return modulesByStudent;
    }
}
