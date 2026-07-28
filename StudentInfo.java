import java.util.Scanner;

public class StudentInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Register Number: ");
        String regNo = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Year of Study: ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter College Name: ");
        String college = sc.nextLine();

        System.out.println();
        System.out.println("-----STUDENT DETAILS-----");
        System.out.println("Name           : " + name);
        System.out.println("Register No    : " + regNo);
        System.out.println("Department     : " + dept);
        System.out.println("Year of Study  : " + year);
        System.out.println("College        : " + college);

        sc.close();
    }
}
