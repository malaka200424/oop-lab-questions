public class Lecturer extends StaffMember {

    private int    courseCount;
    private double paymentPerCourse;

    public Lecturer(String fullName, String staffId, String department,
                    int courseCount, double paymentPerCourse) {
        super(fullName, staffId, department);   // reuse parent constructor
        this.courseCount      = courseCount;
        this.paymentPerCourse = paymentPerCourse;
    }

    @Override
    public double calculateMonthlyPayment() {
        return courseCount * paymentPerCourse;
    }

    public void displayLecturerDetails() {
        displayBasicDetails();   // inherited final method
        System.out.println("Courses    : " + courseCount);
        System.out.println("Pay/Course : " + paymentPerCourse);
    }
}