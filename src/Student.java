public class Student {
    String name;
    String id;
    private Course enrolledCourse;

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public void enrollInCourse(Course course) {
        this.enrolledCourse = course;
    }

    public void displayStudentInfo(){
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}
