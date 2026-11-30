public class Module {
    // loading in all the info needed for each class
    private final String moduleCode;
    private final String moduleName;
    private final String programme;
    private final int semester;
    private final int credits;

    // storing the info for each class
    public Module(String moduleCode, String moduleName, String programme,
                  int semester, int credits) {
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
        this.programme = programme;
        this.semester = semester;
        this.credits = credits;
    }

    // returning the modules
    public String getModuleCode() {
        return moduleCode;
    }
    public String getModuleName() {
        return moduleName;
    }
    public String getProgramme() {
        return programme;
    }
    public int getSemester() {
        return semester;
    }
    public int getCredits() {
        return credits;
    }
}
