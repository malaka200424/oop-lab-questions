package question03;

public class StudentDisplayMain {

    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();

        studentDAO.addStudent(new Student(1, "Nimal Perera", 82));
        studentDAO.addStudent(new Student(2, "Kamal Silva", 74));
        studentDAO.addStudent(new Student(3, "Sunethra Fernando", 91));

        System.out.println ("Student List");
        studentDAO.displayAllStudents();
    }
}