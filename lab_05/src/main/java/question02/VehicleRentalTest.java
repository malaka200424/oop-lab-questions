package question02;

public class VehicleRentalTest {

    public static void main(String[] args) {

        // This is runtime polymorphism because Vehicle references hold Car and Bike objects.
        // Java decides which calculateRentalCost() method to call at runtime based on
        // the actual object type, not the reference type.

        Vehicle vehicle1 = new Car("CAR-001", "Toyota", 3, 5000.0);
        Vehicle vehicle2 = new Bike("BIKE-001", "Honda", 5, 300.0);

        System.out.println("--- Car Details ---");
        vehicle1.displayVehicleInfo();
        double carCost = vehicle1.calculateRentalCost();
        System.out.println("Rental Cost: " + carCost);

        System.out.println();

        System.out.println("--- Bike Details ---");
        vehicle2.displayVehicleInfo();
        double bikeCost = vehicle2.calculateRentalCost();
        System.out.println("Rental Cost: " + bikeCost);
    }
}