public class Car extends RoadVehicle {
    private String carType;
    
    public Car() {
        this("", 0, 0);
    }

    public Car(String c, int w, int p) {
        super(w, p);
        setType(c);
    }

    public Car(String c, int w, int p, double value) {
        super(w, p, value);
        setType(c);
    }

    public void setType(String t) {
        carType = t;
    }

    public String getType() {
        return carType;
    }

    @Override
    public double calculateDuty() {
        return getImportValue() * CARTAXRATE;
    }
}