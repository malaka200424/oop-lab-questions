// department is protected in StaffMember, so child classes like LabAssistant
// can access it directly without a getter — it is visible within the class hierarchy.
public class LabAssistant extends StaffMember {

    private int    hoursWorked;
    private double hourlyRate;

    public LabAssistant(String fullName, String staffId, String department,
                        int hoursWorked, double hourlyRate) {
        super(fullName, staffId, department);
        this.hoursWorked = hoursWorked;
        this.hourlyRate  = hourlyRate;
    }

    @Override
    public double calculateMonthlyPayment() {
        return hoursWorked * hourlyRate;
    }

    public void displayLabAssistantDetails() {
        displayBasicDetails();
        System.out.println("Hours      : " + hoursWorked);
        System.out.println("Hourly Rate: " + hourlyRate);
    }
}