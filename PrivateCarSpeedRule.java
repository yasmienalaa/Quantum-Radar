public class PrivateCarSpeedRule implements Rule {
    public String getRuleName() {
        return "Private car speed limit";
    }

    @Override
    public Violations check(Observation ob) {
        if (ob.getCarType()==CarType.PRIVATE && ob.getSpeed() > 80) {
            return new Violations(getRuleName(), "speed of " + ob.getSpeed() + " exceeded max allowed 80", 300);
        }
        return null;
    }
}
