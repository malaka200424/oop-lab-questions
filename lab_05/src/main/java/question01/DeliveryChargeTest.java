package question01;

public class DeliveryChargeTest {

    public static void main(String[] args) {

        // This is compile-time polymorphism because Java decides which calculateCharge method
        // to call based on the number and types of parameters at compile time, not at runtime.

        DeliveryChargeCalculator calculator = new DeliveryChargeCalculator();

        double charge1 = calculator.calculateCharge(500.0);
        System.out.println("Base charge only: " + charge1);

        double charge2 = calculator.calculateCharge(500.0, 3.0);
        System.out.println("Base charge + distance (3km): " + charge2);

        double charge3 = calculator.calculateCharge(500.0, 3.0, 2.0);
        System.out.println("Base charge + distance (3km) + weight (2kg): " + charge3);

        double charge4 = calculator.calculateCharge(500.0, true);
        System.out.println("Base charge + express delivery: " + charge4);
    }
}