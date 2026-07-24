public class Violations {
    private String ruleName;
    private String desc;
    private int fees;

    public Violations(String ruleName, String text, int money) {
        this.ruleName = ruleName;
        this.desc = text;
        this.fees = money;
    }

    public String getRuleName() {
        return ruleName;
    }

    public String getViolationsDesc() {
        return desc;
    }

    public int getViolationsFees() {
        return fees;
    }
}
