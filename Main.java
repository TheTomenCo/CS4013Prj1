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

    private static final int Credits = 6;

    private static final String[][] grades = {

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

            // Initialise QCA
            double QCASEM = 0.0;
            int totalModules = 0;
            double cumulativePoints = 0.0;
            double cumulativeCredits = 0.0;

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

                    // Checks if it's an A1
                    if (grade >= 80) {
                        System.out.println("The student got an A1");
                        QCASEM = QCASEM + 4.0;
                        totalModules++;
                    }

                    // Checks if it's an A2
                    else if (grade >= 72) {
                        System.out.println("The student got an A2");
                        QCASEM = QCASEM + 3.6;
                        totalModules++;
                    }

                    // Checks if it's a B1
                    else if (grade >= 64) {
                        System.out.println("The student got a B1");
                        QCASEM = QCASEM + 3.2;
                        totalModules++;
                    }

                    // Checks if it's a B2
                    else if (grade >= 60) {
                        System.out.println("The student got a B2");
                        QCASEM = QCASEM + 3.0;
                        totalModules++;
                    }

                    // Checks if it's a B3
                    else if (grade >= 56) {
                        System.out.println("The student got a B3");
                        QCASEM = QCASEM + 2.8;
                        totalModules++;
                    }

                    // Checks if it's a C1
                    else if (grade >= 52) {
                        System.out.println("The student got a C1");
                        QCASEM = QCASEM + 2.6;
                        totalModules++;
                    }
                    break;
                }

                    // Checks if it's a C2
                    else if (grade >= 48) {
                        System.out.println("The student got a C2");
                        QCASEM = QCASEM + 2.4;
                        totalModules++;
                    }
                    break;

                    // Checks if it's a C3
                    else if (grade >= 40) {
                        System.out.println("The student got a C3");
                        QCASEM = QCASEM + 2.0;
                        totalModules++;
                    }

                    // Checks if it's a D1
                    else if (grade >= 35) {
                        System.out.println("The student got a D1");
                        QCASEM = QCASEM + 1.6;
                        totalModules++;
                    }

                    // Checks if it's an F
                    else {
                        System.out.println("You failed");
                        totalModules++;
                    }
                }
            }
        }

            // Calculate QCA and determine award together
            double totalCredits = 0;
            double totalPoints = 0.0;

            totalPoints = QCASEM*6;
            totalCredits = totalModules*6;
            double semesterQCA = totalPoints / totalModules;

            cumulativeCredits += totalCredits;
            cumulativePoints+= totalPoints;



            double cumulativeQCA = Math.round((totalPoints / totalCredits) * 100) / 100.00;




    // asks the user for information like student ID
    private static String readText(String prompt) {

            if ( cumulativeQCA >= 3.4) {
                award = "First class honours";
            } else if (cumulativeQCA >= 3.0) {
                award = "2.1 Second grade honours";
            } else if (cumulativeQCA >= 2.6) {
                award = "2.2 Second grade honours";
            } else if (cumulativeQCA >= 2.0) {
                award = "Third honours";
            } else {
                award = "You failed";
            }
        }
    }

            System.out.println("You got a " + cumulativeQCA +
                    " so you gained a " + award);

            // Store QCA and award for the transcript
            studentQCA[i] = cumulativeQCA;
            studentAwards[i] = award;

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
