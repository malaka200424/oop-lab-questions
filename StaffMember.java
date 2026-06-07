// StaffMember is abstract because it serves as a blueprint only.
// No object should be created directly from it.
// Child classes (Lecturer, LabAssistant) must provide their own calculateMonthlyPayment() logic.

public abstract class StaffMember {

    private String fullName;           // private: hidden from outside code
    private final String staffId;      // private final: cannot change after object creation
    protected String department;       // protected: accessible by child classes directly

    // static: shared across ALL StaffMember objects — tracks total staff created
    private static int staffCount = 0;

    // Constructor
    public StaffMember(String fullName, String staffId, String department) {
        this.fullName   = fullName;
        this.staffId    = staffId;
        this.department = department;
        staffCount++;   // increment every time a new child object is created
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public String getFullName()   { return fullName; }
    public String getStaffId()    { return staffId; }
    public String getDepartment() { return department; }

    // ── final method: child classes must NOT override this ───────────────────
    public final void displayBasicDetails() {
        System.out.println("Name       : " + fullName);
        System.out.println("Staff ID   : " + staffId);
        System.out.println("Department : " + department);
    }

    // ── abstract: each child class MUST provide its own payment calculation ──
    public abstract double calculateMonthlyPayment();

    // ── Static methods (Q5) ──────────────────────────────────────────────────
    public static void showSystemName() {
        System.out.println("System: Campus Staff Payment System");
    }

    public static int getStaffCount() {
        return staffCount;
    }

    // ── Encapsulation: controlled department update (Q6) ─────────────────────
    // changeDepartment() provides controlled access — it validates the input
    // before updating, preventing empty or invalid department names from being set.
    public void changeDepartment(String newDepartment) {
        if (newDepartment == null || newDepartment.isEmpty()) {
            System.out.println("Department not updated: value cannot be empty.");
            return;
        }
        this.department = newDepartment;
    }

    // final: this notice is the same for every staff member and must not be overridden
    public final void showCommonNotice() {
        System.out.println("[Notice] All staff must submit monthly reports on time.");
    }
}