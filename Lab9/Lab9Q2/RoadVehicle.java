public class RoadVehicle implements ImportDuty {
    private int wheels;
    private int passengers;
    private double importValue;

    public RoadVehicle() {
        this(0, 0, 0);
    }

    public RoadVehicle(int w, int p) {
        this(w, p, 0);
    }

    public RoadVehicle(int w, int p, double value) {
        setWheels(w);
        setPass(p);
        setImportValue(value);
    }

    public void setWheels(int num) {
        wheels = num;
    }

    public int getWheels() {
        return wheels;
    }

    public void setPass(int num) {
        passengers = num;
    }

    public int getPass() {
        return passengers;
    }

    public void setImportValue(double value) {
        importValue = value;
    }

    public double getImportValue() {
        return importValue;
    }

    public double calculateDuty() {
        return 0;
    }
}