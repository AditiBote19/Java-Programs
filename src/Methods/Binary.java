package Methods;
import java.util.*;

public class Binary {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        // Binary to Decimal
	        System.out.print("Enter Binary Number: ");
	        String binary = sc.nextLine();

	        int binaryDecimal = Integer.parseInt(binary, 2);

	        System.out.println("Binary to Decimal = " + binaryDecimal);

	        // Octal to Decimal
	        System.out.print("Enter Octal Number: ");
	        String octal = sc.nextLine();

	        int octalDecimal = Integer.parseInt(octal, 8);

	        System.out.println("Octal to Decimal = " + octalDecimal);

	        // Hexadecimal to Decimal
	        System.out.print("Enter Hexadecimal Number: ");
	        String hexa = sc.nextLine();

	        int hexaDecimal = Integer.parseInt(hexa, 16);

	        System.out.println("Hexadecimal to Decimal = " + hexaDecimal);

	}

}
