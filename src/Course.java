public class Course {
    int courseId;      // requirement: courseld (int)
    String courseName; // requirement: courseName (String)]
    double fee;        // requirement: fee (double)

    // Constructor to initialize course fields 
    public Course(int id, String name, double courseFee) {
        this.courseId = id;
        this.courseName = name;
        this.fee = courseFee;
    }

    public String toString() {
        return "Course ID: " + courseId + " | Name: " + courseName + " | Fee: " + fee;
    }
}