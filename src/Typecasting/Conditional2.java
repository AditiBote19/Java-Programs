package Typecasting;
import java.util.Scanner;

public class Conditional2 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter a letter:");
		char ch = sc.next().charAt(0); 
		if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
			System.out.print("vowel");
		}
		else {
			System.out.print("constant");
		}
		

	}

}
