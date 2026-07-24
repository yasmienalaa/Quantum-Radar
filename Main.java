import java.sql.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Radar radar = new Radar();
        
        Observation obs1 = new Observation("ABC1234", new Date(System.currentTimeMillis()), CarType.TRUCK, 75, true);
        radar.observe(obs1);
        
        Observation obs2 = new Observation("XYZ5678", new Date(System.currentTimeMillis()), CarType.PRIVATE, 95, false);
        radar.observe(obs2);
        
        Observation obs3 = new Observation("YAS9101", new Date(System.currentTimeMillis()), CarType.PRIVATE, 70, true);
        radar.observe(obs3);
        
        List<Fine> fines = radar.getAllPossibleFines();
        for (Fine x : fines) {
            x.printFine();
        }

        System.out.println("Violated rules counts:");
        radar.getViolatedRuleCounts();
    }
}
