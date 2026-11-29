import java.util.*;

public class TranscriptManager {
    // bringing in QCAs and results
    private final QCACalculator calculator = new QCACalculator();
    private final recordModuleResults gradeCalculator =
            new recordModuleResults();

    // printing the actual transcript
    public void printTranscript(Student student, List<Result> allResults,
                                Map<String, Module> modules) {
        List<Result> results = new ArrayList<>();

        for (Result result : allResults) {
            if (result.getStudentID().equalsIgnoreCase(student.getStudentID())) {
                results.add(result);
            }
        }

        results.sort(Comparator.comparingInt(Result::getAcademicYear)
                .thenComparingInt(Result::getSemester)
                .thenComparing(Result::getModuleCode));

        // student info first
        System.out.println("\n========================================");
        System.out.println("             STUDENT TRANSCRIPT");
        System.out.println("========================================");
        System.out.println("Student Name: " + student.getName());
        System.out.println("Student ID: " + student.getStudentID());
        System.out.println("Programme: " + student.getProgramme());
        System.out.println("----------------------------------------");

        // prints this if there are no results found
        if (results.isEmpty()) {
            System.out.println("No results recorded.");
        }

        // prints out the info on the grades
        for (Result result : results) {
            Module module = modules.get(result.getModuleCode());

            String moduleName = module == null
                    ? result.getModuleCode()
                    : module.getModuleName();

            System.out.println("Academic year: " + result.getAcademicYear());
            System.out.println("Semester: " + result.getSemester());
            System.out.println("Module: " + moduleName);
            System.out.println("Module code: " + result.getModuleCode());
            System.out.println("Grade: " + result.getGrade() + "%");
            System.out.println("Grade points: " +
                    gradeCalculator.gradeToQCA(result.getGrade()));
            System.out.println();
        }

        // total qca and awards
        List<Module> moduleList = new ArrayList<>(modules.values());

        double programmeQCA =
                calculator.calculateQCA(results, moduleList);

        System.out.println("----------------------------------------");
        System.out.printf("Programme QCA (recorded results): %.2f%n",
                programmeQCA);
        System.out.println("Award indicator: " +
                gradeCalculator.getAward(programmeQCA));
        System.out.println("========================================");
    }
}
