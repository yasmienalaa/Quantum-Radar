import java.util.List;

public class Fine {
    private String plateNum;
    private List<Violations> vio;

    public Fine(String plateNum, List<Violations> v) {
        this.plateNum = plateNum;
        this.vio = v;
    }

    public String getPlateNum() {
        return plateNum;
    }

    public List<Violations> getViolations() {
        return vio;
    }

    public int getTotalAmount() {
        int total = 0;
        for (Violations x : vio) {
            total += x.getViolationsFees();
        }
        return total;
    }

    public void printFine() {
        System.out.println("Traffic for car " + plateNum);
        System.out.println("Total amount: " + getTotalAmount() + " EGP");
        System.out.println("Violations:");
        for (Violations x : vio) {
            System.out.println("- " + x.getViolationsDesc() + " : " + x.getViolationsFees() + " EGP");
        }
    }
}
