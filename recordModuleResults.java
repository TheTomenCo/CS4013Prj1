public class recordModuleResults {
    // this is used by the qca calculater
    // takes te grade and turns it into a qca
    public double gradeToQCA(int grade) {
        if (grade >= 80) return 4.0;
        else if (grade >= 72) return 3.6;
        else if (grade >= 64) return 3.2;
        else if (grade >= 60) return 3.0;
        else if (grade >= 56) return 2.8;
        else if (grade >= 52) return 2.6;
        else if (grade >= 48) return 2.4;
        else if (grade >= 40) return 2.0;
        else if (grade >= 35) return 1.6;
        else return 0.0;
    }

    // figures out awards based off qca
    public String getAward(double qca) {
        if (qca >= 3.4) return "First class honours";
        else if (qca >= 3.0) return "2.1 Second class honours";
        else if (qca >= 2.6) return "2.2 Second class honours";
        else if (qca >= 2.0) return "Third class honours";
        else return "Below award threshold";
    }
}
