package Typecasting;
import java.util.*;

public class Table {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the no. you want table:");
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<=10;i++) {
			sum=i*n;
			System.out.println(sum);
		}

	}

}
