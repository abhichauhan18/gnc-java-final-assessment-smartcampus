import java.util.ArrayList;
import java.util.HashMap;

public class EnrollmentManager {
    // List to store multiple students 
    ArrayList<Student> students = new ArrayList<Student>();
    // List to store multiple courses
    ArrayList<Course> courses = new ArrayList<Course>();
    // HashMap for quick lookup of student and their courses
    HashMap<Integer, ArrayList<String>> enrollments = new HashMap<Integer, ArrayList<String>>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void addCourse(Course c) {
        courses.add(c);
    }

    public void enroll(int sid, String cName) {
        // If student is new to enrollment, create a new list for them
        if (!enrollments.containsKey(sid)) {
            enrollments.put(sid, new ArrayList<String>());
        }
        enrollments.get(sid).add(cName);
    }

    public void displayStudents() {
        for (Student s : students) {
            System.out.println(s.toString());
        }
    }

    public void displayEnrollments() {
        for (Integer id : enrollments.keySet()) {
            System.out.println("Student ID: " + id + " enrolled in: " + enrollments.get(id));
        }
    }
}