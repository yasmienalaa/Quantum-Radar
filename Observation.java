import java.sql.Date;

public class Observation{
    private String PlateNumber;
    private Date date;
    private CarType CarType;
    private int speed;
    private boolean SeatbeltFastened;

    public Observation(String plateNum,Date date,CarType carTy,int speed,boolean seat) {
        this.PlateNumber=plateNum;
        this.date=date;
        this.CarType=carTy;
        this.speed=speed;
        this.SeatbeltFastened=seat;
    }

    public String getPlateNumber() {
        return PlateNumber;
    }

    public Date getDate() {
        return date;
    }

    public CarType getCarType() {
        return CarType;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isSeatbeltFastened() {
        return SeatbeltFastened;
    }
}
