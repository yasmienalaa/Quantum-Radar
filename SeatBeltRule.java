public class SeatBeltRule implements Rule {
    public String getRuleName() {
        return "Seatbelt rule";
    }

    @Override
    public Violations check(Observation ob) {
        if (!ob.isSeatbeltFastened()) {
            return new Violations(getRuleName(), "Seatbelt not fastened", 100);
        }
        return null;
    }
}
