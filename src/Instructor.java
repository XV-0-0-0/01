public class Instructor {
    String name;
    String employeeId;
    Course assignedCourse;

    public Instructor(String name, String employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public void assignCourse(Course course) {
        this.assignedCourse = course;
    }

    public void displayInstructorInfo() {
        System.out.println("Instructor: " + name + " (ID: " + employeeId + ")");
        if (assignedCourse != null) {
            System.out.print("Teaching: ");
            assignedCourse.displayCourseInfo();
        } else {
            System.out.println("No course assigned yet");
        }
    }
}
