package Typecasting;

public class Palindrome {

	public static void main(String[] args) {
		int rev=0;
		int num;
		num=456727654;
		int n=456727654;
	     while(num>0) {
	    	 
	     int digit=num%10;
	      rev=rev*10+digit;
	      num=num/10;
	      }
	     System.out.println(rev);
	     if(n==rev) {
	    	  System.out.print("no.is palindrom");
	     }else {
	    	 System.out.print("no");
	     }
	}

}
