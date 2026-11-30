
import java.util.List;

public class QCACalculator {

    // takes your percentage and turns it into a QCA
    public double calculateGradeQCA(double grade) {

        if (grade >= 80) {
            return 4.0;
        } else if (grade >= 72) {
            return 3.6;
        } else if (grade >= 64) {
            return 3.2;
        } else if (grade >= 60) {
            return 3.0;
        } else if (grade >= 56) {
            return 2.8;
        } else if (grade >= 52) {
            return 2.6;
        } else if (grade >= 48) {
            return 2.4;
        } else if (grade >= 40) {
            return 2.0;
        } else if (grade >= 35) {
            return 1.6;
        } else {
            return 0.0;
        }
    }

    // calculating the actual QCA
    public double calculateQCA(List<Result> results,
                               List<Module> modules) {

        double totalQCA = 0.0;
        int totalCredits = 0;

        for (Result result : results) {

            for (Module module : modules) {

                if (result.getModuleCode().equalsIgnoreCase(
                        module.getModuleCode())) {

                    // getGrade() already returns an int
                    int grade = result.getGrade();

                    totalQCA += calculateGradeQCA(grade)
                            * module.getCredits();

                    totalCredits += module.getCredits();

                    break;
                }
            }
        }

        if (totalCredits == 0) {
            return 0.0;
        }

        return totalQCA / totalCredits;
    }

    // figures out the award the student receives based on QCA
    public String calculateAward(double QCA) {

        if (QCA >= 3.4) {
            return "First class honours";
        } else if (QCA >= 3.0) {
            return "2.1 Second class honours";
        } else if (QCA >= 2.6) {
            return "2.2 Second class honours";
        } else if (QCA >= 2.0) {
            return "Third class honours";
        } else {
            return "Below award threshold";
        }
    }
}
