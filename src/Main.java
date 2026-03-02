import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();
        ArrayList<Instructor> instructors = new ArrayList<>();

        Course se = new Course("Software Engineering", "Vist001", 6);
        courses.add(se);
        Instructor prof = new Instructor("Mr. Omar", "Emp1001");
        prof.assignCourse(se);
        instructors.add(prof);

        boolean running = true;
        while (running) {
            System.out.println("\nUniversity Management System\n");
            System.out.println("1)Add Student");
            System.out.println("2)Add Course");
            System.out.println("3)Assign Course to Student");
            System.out.println("4)Display All Data");
            System.out.println("5)Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: "); String name = scanner.nextLine();
                    System.out.print("ID: "); String id = scanner.nextLine();
                    students.add(new Student(name, id));
                    break;
                case 2:
                    System.out.print("Course Name: "); String cName = scanner.nextLine();
                    System.out.print("Code: "); String cCode = scanner.nextLine();
                    System.out.print("Credits: "); int credits = scanner.nextInt();
                    courses.add(new Course(cName, cCode, credits));
                    break;
                case 3:
                    if (students.isEmpty() || courses.isEmpty()) {
                        System.out.println("Error: Add students/courses first");
                        break;
                    }
                    students.get(0).enrollInCourse(courses.get(0));
                    System.out.println("Enrolled first student in first course");
                    break;
                case 4:
                    System.out.println("\n--- University report ---");
                    for (Student s : students) s.displayStudentInfo();
                    for (Instructor i : instructors) i.displayInstructorInfo();
                    break;
                case 5:
                    running = false;
                    break;
            }
        }
        scanner.close();
    }
}