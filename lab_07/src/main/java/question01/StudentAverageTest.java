package question01;

public class StudentAverageTest {

    public static void main(String[] args) {

        StudentAverageCalculator calculator = new StudentAverageCalculator(250, 0);

        // ArithmeticException occurs because dividing by zero is not allowed in integer division
        try {
            int average = calculator.calculateAverage();
            System.out.println("Average: " + average);
        } catch (ArithmeticException e) {
            System.out.println("Error: Number of students cannot be zero.");
        } finally {
            System.out.println("Average calculation completed.");
        }

        System.out.println("Program continues...");
    }
}