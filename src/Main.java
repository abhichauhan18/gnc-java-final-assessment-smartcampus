import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EnrollmentManager manager = new EnrollmentManager();

        while (true) {
            // Menu options as per user story
            System.out.println("\n--- SmartCampus Menu ---");
            System.out.println("1. Add Student\n2. Add Course\n3. Enroll Student\n4. View Students\n5. View Enrollments\n6. Process Enrollment\n7. Exit");
            System.out.print("Select choice: ");
            
            try {
                int choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    manager.addStudent(new Student(id, name, email));

                } else if (choice == 2) {
                    System.out.print("Enter Course ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Enter Fee: ");
                    double fee = sc.nextDouble();
                    
                    // Custom Exception check
                    if (fee < 0) {
                        throw new InvalidInputException("Course fee cannot be negative!");
                    }
                    manager.addCourse(new Course(cid, cname, fee));

                } else if (choice == 3) {
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course Name: ");
                    String cname = sc.nextLine();
                    manager.enroll(sid, cname);

                } else if (choice == 4) {
                    manager.displayStudents();

                } else if (choice == 5) {
                    manager.displayEnrollments();

                } else if (choice == 6) {
                    // Start Background Thread 
                    EnrollmentProcessor ep = new EnrollmentProcessor();
                    ep.start();

                } else if (choice == 7) {
                    System.out.println("Exiting System...");
                    break;
                }
            } catch (InvalidInputException e) {
                System.out.println("Custom Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("System Error: Invalid input detected.");
                sc.nextLine(); // Clear scanner buffer [cite: 44]
            }
        }
    }
}