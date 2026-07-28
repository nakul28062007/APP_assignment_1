import java.util.Scanner;

public class SwapWithTemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter roll number of student 1: ");
        int roll1 = sc.nextInt();

        System.out.print("Enter roll number of student 2: ");
        int roll2 = sc.nextInt();

        int temp = roll1;
        roll1 = roll2;
        roll2 = temp;

        System.out.println("After swapping:");
        System.out.println("Roll number of student 1 = " + roll1);
        System.out.println("Roll number of student 2 = " + roll2);
    }
}
