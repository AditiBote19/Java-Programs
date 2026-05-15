package Arrays;
import java.util.*;

public class evensum_oddsum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int []arr=new int[8];
		for(int i=0;i<arr.length;i++) {
		System.out.println("enter the array element:");
		arr[i]=sc.nextInt();
		}
		int sum=0;
		int sumodd=0;
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]%2==0) {
				sum= sum+ arr[i];
			}
			else {
				sumodd=sumodd+arr[i];
			}
					
		}
		System.out.print("even sum:"+sum+ "odd sum:"+sumodd);

	}

}
