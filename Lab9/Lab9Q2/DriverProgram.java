public class DriverProgram {

    public static void main(String[] args) {

        Car car = new Car("Jeep", 4, 5, 20000);
        Hgv hgv = new Hgv(12000, 6, 2, 80000);

        System.out.println("CAR");
        System.out.println("Type: " + car.getType());
        System.out.println("Wheels: " + car.getWheels());
        System.out.println("Passengers: " + car.getPass());
        System.out.println("Import Duty: €" + car.calculateDuty());

        System.out.println();

        System.out.println("HGV");
        System.out.println("Cargo: " + hgv.getCargo());
        System.out.println("Wheels: " + hgv.getWheels());
        System.out.println("Passengers: " + hgv.getPass());
        System.out.println("Import Duty: €" + hgv.calculateDuty());
    }
}