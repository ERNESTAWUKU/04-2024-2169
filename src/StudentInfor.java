import java.util.Scanner;

public class StudentInfor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Student information
        System.out.print("Enter Full Name: ");
        String fullName = input.nextLine();

        System.out.print("Enter Index Number: ");
        String indexNumber = input.nextLine();

        System.out.print("Enter Age: ");
        int age = input.nextInt();

        System.out.print("Enter Gender (M/F): ");
        char gender = input.next().charAt(0);

        input.nextLine(); // Clear buffer

        System.out.print("Enter Department: ");
        String department = input.nextLine();

        System.out.print("Enter Level: ");
        int level = input.nextInt();

        System.out.print("Enter GPA: ");
        double gpa = input.nextDouble();

        // adult status
        String adultStatus;
        if (age >= 18) {
            adultStatus = "YES";
        } else {
            adultStatus = "NO";
        }

        // Academic Classification
        String academics;

        if (gpa >= 3.5 && gpa <= 4.0) {
            academics = "First Class";
        } else if (gpa >= 3.0) {
            academics = "Second Class Upper";
        } else if (gpa >= 2.5) {
            academics = "Second Class Lower";
        } else {
            academics = "Pass";

        }
    }
}
