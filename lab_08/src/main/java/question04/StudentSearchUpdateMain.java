package question04;

public class StudentSearchUpdateMain {

    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();

        System.out.println("--- Before Update ---");
        studentDAO.findStudentById(1);

        studentDAO.updateStudentMark(1, 95);

        System.out.println("--- After Update ---");
        studentDAO.findStudentById(1);
    }
}