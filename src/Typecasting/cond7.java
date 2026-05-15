package Typecasting;
import java.util.Scanner;

public class cond7 {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num;
        int sum = 0;

        while (true) {

            System.out.print("Enter a positive number (0 to stop): ");
            num = sc.nextInt();

            if (num == 0) {
                break;   // terminate loop
            }

            if (num > 0) {
                sum = sum + num;
            }
        }

        System.out.println("Sum = " + sum);

	}

}
