
import java.util.Scanner;
import java.util.ArrayList;

class Student {
    int studentId;
    String studentName;
    String status;

    ArrayList<String> studentList = new ArrayList<>();


    Student(int studentId, String studentName, String status) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.status = status;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("attendence status:" +   status);
    }
}


public class AttendanceManagemen {

    public static void main(String[] args) {

        // Creating an ArrayList
        ArrayList<Student> studentList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number of students");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i=0; i < n; i++){
        
        System.out.println("enter a student ID");
        int id = sc.nextInt();
        sc.nextInt();

        System.out.println("enter student name: ");
        String name = sc.nextLine();
    
        // Adding students to ArrayList        
        System.out.println("Enter attendance status:");
        String status = sc.nextLine();
        
        Student s1=new Student(id, name, status);
        studentList.add(s1);

        }

        // Initializing counters
        int present = 0;
        int absent = 0;

        System.out.println("===== STUDENT DETAILS =====");

        // Displaying students and counting attendance
        for (Student s : studentList) {

            s.display();
            System.out.println("-------------------------");

            if (s.status.equalsIgnoreCase("Present")) {
                System.out.println("Student is present");
                present++;
            }
            else if (s.status.equalsIgnoreCase("Absent")) {
                System.out.println("Student is absent");
                absent++;
            }
        }

        // Displaying attendance summary
        int totalStudents = studentList.size();

        System.out.println("\n===== ATTENDANCE SUMMARY =====");

        System.out.println("Total Students: " + totalStudents);
        System.out.println("Total Present: " + present);
        System.out.println("Total Absent: " + absent);

        // Calculating attendance percentage
        if (totalStudents == 0) {
            System.out.println("No students are there.");
        }
        else {
            double attendancePercentage =
                    ((double) present / totalStudents) * 100;

            System.out.println("Attendance Percentage: "
                    + attendancePercentage + "%");
                   

        }
        sc.close();
    }
}
