public class Student {
    int studentId; // requirement: studentId (int)
    String name;   // requirement: name (String)
    String email;  // requirement: email (String) 

    // Constructor to initialize student fields 
    public Student(int id, String studentName, String studentEmail) {
        this.studentId = id;
        this.name = studentName;
        this.email = studentEmail;
    }

    // Method to return data as a string 
    public String toString() {
        return "ID: " + studentId + " | Name: " + name + " | Email: " + email;
    }
}