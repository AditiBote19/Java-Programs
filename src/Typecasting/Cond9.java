package Typecasting;
import java.util.Scanner;

public class Cond9 {

	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	   int num;
	   int sum=0;
	   do{
		   System.out.print("Enter a number");
			  num= sc.nextInt();
			  if(num==0) {
				  break;
			  }
			  if(num>0) {
				  sum=sum+num;
			  }
			 
		   
	   }  
	   while(true);
	   System.out.println("the sum is:"+sum);
	}

}
