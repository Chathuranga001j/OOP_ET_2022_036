
package LW_03;

public class Q_04 {
    public static void main(String[] args) {
        Lecturer lect = new Lecturer("Dr. Nimal Fernando", "OOP");
        Course course = new Course("Object Oriented Programming", "CS101", lect);

        StudentsCourse student = new StudentsCourse("Saman Perera", "BSc Computer Science", "CS101");

        System.out.println("Course: " + course);
        System.out.println("Student: " + student);
    }
}
