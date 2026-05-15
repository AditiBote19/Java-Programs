package Methods;
import java.util.*;
public class Sumofnterms {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number n:");
         int n= sc.nextInt();
        System.out.print("Sum:"+sum(n));
         
	}
	static int sum(int n) {
		int sum=n*(n+1)/2;
		return sum;
	}

}
