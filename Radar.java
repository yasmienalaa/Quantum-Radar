import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Radar {
    private List<Observation> observations = new ArrayList<>();
    private List<Rule> rules = new ArrayList<>();
    private List<Fine> fines = new ArrayList<>();

    public Radar() {
        initializeRules();
    }

    private void initializeRules() {
        rules.add(new TruckSpeedRule());
        rules.add(new PrivateCarSpeedRule());
        rules.add(new SeatBeltRule());
    }

    public void observe(Observation ob) {
        observations.add(ob);

        List<Violations> violations = new ArrayList<>();
        for (Rule x : rules) {
            Violations violation = x.check(ob);
            if (violation != null) {
                violations.add(violation);
            }
        }

        if (!violations.isEmpty()) {
            fines.add(new Fine(ob.getPlateNumber(), violations));
        }
    }

    public List<Fine> getAllPossibleFines() {
        return fines;
    }

    public void getViolatedRuleCounts() {

        Map<String, Integer> counts = new HashMap<>();

        for (Fine x : fines) {

            for (Violations y : x.getViolations()) {

                String rule = y.getRuleName();

                if (counts.containsKey(rule)) {
                    counts.put(rule, counts.get(rule) + 1);
                } else {
                    counts.put(rule, 1);
                }
            }
        }

        for (String rule : counts.keySet()) {
            System.out.println(rule + " : " + counts.get(rule));
        }
    }

}
