public class Hgv extends RoadVehicle {
    private int cargo;
    
    public Hgv() {
        this(0, 0, 0);
    }

    public Hgv(int c, int w, int p) {
        super(w, p);
        setCargo(c);
    }

    public Hgv(int c, int w, int p, double value) {
        super(w, p, value);
        setCargo(c);
    }

    public void setCargo(int size) {
        cargo = size;
    }

    public int getCargo() {
        return cargo;
    }

    @Override
    public double calculateDuty() {
        return getImportValue() * HGVTAXRATE;
    }
}