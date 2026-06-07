public class Lab04Main {
    public static void main(String[] args) {

        // --- System header ---
        StaffMember.showSystemName();
        UniversityPolicy.showPolicyHeader();
        System.out.println("University: " + UniversityPolicy.UNIVERSITY_NAME);
        System.out.println();

        // --- Create 3 staff objects (Q5: 2 Lecturers + 1 LabAssistant) ---
        Lecturer     lec1 = new Lecturer    ("Dr. Amal Perera",  "L-001", "Computing",  4, 15000);
        Lecturer     lec2 = new Lecturer    ("Ms. Nimal Silva",  "L-002", "Mathematics", 3, 12000);
        LabAssistant lab1 = new LabAssistant("Mr. Kasun Jayawardena", "LA-001", "Computing", 80, 350);

        // --- Change one department (Q6) ---
        lab1.changeDepartment("Engineering");
        System.out.println();

        // --- Display all 3 staff members ---
        System.out.println("--- Lecturer 1 ---");
        lec1.displayLecturerDetails();
        System.out.println("Monthly Payment: Rs. " + lec1.calculateMonthlyPayment());
        System.out.println("Bonus Estimate : Rs. " + UniversityPolicy.calculateBonus(lec1.calculateMonthlyPayment()));
        lec1.showCommonNotice();
        System.out.println();

        System.out.println("--- Lecturer 2 ---");
        lec2.displayLecturerDetails();
        System.out.println("Monthly Payment: Rs. " + lec2.calculateMonthlyPayment());
        System.out.println("Bonus Estimate : Rs. " + UniversityPolicy.calculateBonus(lec2.calculateMonthlyPayment()));
        lec2.showCommonNotice();
        System.out.println();

        System.out.println("--- Lab Assistant ---");
        lab1.displayLabAssistantDetails();
        System.out.println("Monthly Payment: Rs. " + lab1.calculateMonthlyPayment());
        System.out.println("Bonus Estimate : Rs. " + UniversityPolicy.calculateBonus(lab1.calculateMonthlyPayment()));
        lab1.showCommonNotice();
        System.out.println();

        // --- Totals ---
        double total = lec1.calculateMonthlyPayment()
                     + lec2.calculateMonthlyPayment()
                     + lab1.calculateMonthlyPayment();

        System.out.println("Total Monthly Payment : Rs. " + total);
        System.out.println("Total Staff Created   : " + StaffMember.getStaffCount());
    }
}