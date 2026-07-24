public class TruckSpeedRule implements Rule {
    public String getRuleName() {
        return "Truck speed limit";
    }

    @Override
    public Violations check(Observation ob) {
        if (ob.getCarType()==CarType.TRUCK && ob.getSpeed() > 60) {
            return new Violations(getRuleName(), "speed of " + ob.getSpeed() + " exceeded max allowed 60", 300);
        }
        return null;
    }
}
