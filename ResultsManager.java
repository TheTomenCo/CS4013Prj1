import java.io.IOException;
import java.util.*;

public class ResultsManager {
    private final List<Result> results = new ArrayList<>();

    public ResultsManager() throws IOException {
        loadResults();
    }

    private void loadResults() throws IOException {
        results.clear();
        for (String[] row : CSVManager.read("results.csv")) {
            if (row.length < 5) continue;
            try {
                results.add(new Result(row[0], row[1],
                        Integer.parseInt(row[2]),
                        Integer.parseInt(row[3]),
                        Integer.parseInt(row[4])));
            } catch (NumberFormatException e) {
                System.out.println("Skipping invalid result row: " +
                        Arrays.toString(row));
            }
        }
    }

    public List<Result> getAllResults() {
        return new ArrayList<>(results);
    }

    public List<Result> getResultsForStudent(String studentID) {
        List<Result> found = new ArrayList<>();
        for (Result result : results) {
            if (result.getStudentID().equalsIgnoreCase(studentID)) {
                found.add(result);
            }
        }
        return found;
    }

    public void submitResult(String studentID, String moduleCode,
                             int semester, int year, int grade)
            throws IOException {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }

        boolean updated = false;
        for (int i = 0; i < results.size(); i++) {
            Result old = results.get(i);
            if (old.getStudentID().equalsIgnoreCase(studentID) &&
                    old.getModuleCode().equalsIgnoreCase(moduleCode) &&
                    old.getSemester() == semester &&
                    old.getAcademicYear() == year) {
                results.set(i, new Result(studentID, moduleCode,
                        semester, year, grade));
                updated = true;
                break;
            }
        }

        if (!updated) {
            results.add(new Result(studentID, moduleCode, semester, year, grade));
        }
        saveResults();
    }

    private void saveResults() throws IOException {
        List<String[]> rows = new ArrayList<>();
        for (Result result : results) {
            rows.add(new String[]{
                    result.getStudentID(),
                    result.getModuleCode(),
                    String.valueOf(result.getSemester()),
                    String.valueOf(result.getAcademicYear()),
                    String.valueOf(result.getGrade())
            });
        }
        CSVManager.write("results.csv",
                "studentID,moduleCode,semester,academicYear,grade", rows);
    }
}
