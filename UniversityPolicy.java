// This class is final because university-wide payment rules should not be
// overridden or customised by any subclass — they apply uniformly to everyone.
public final class UniversityPolicy {

    public static final String UNIVERSITY_NAME = "Sri Lanka Institute of Technology";
    public static final double BONUS_RATE       = 0.10;   // 10 % bonus

    public static void showPolicyHeader() {
        System.out.println("==============================================");
        System.out.println("  " + UNIVERSITY_NAME);
        System.out.println("  Campus Staff Payment System");
        System.out.println("==============================================");
    }

    public static double calculateBonus(double monthlyPayment) {
        return monthlyPayment * BONUS_RATE;
    }
}