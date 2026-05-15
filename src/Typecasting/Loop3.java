package Typecasting;

public class Loop3 {
 // reverse of a number
	public static void main(String[] args) {
		int num=45672;
		int rev=0;
		while(num>0) {
			int digit=num%10;//concept of remainder always give last digit;aa remainder lese
			rev=rev*10+digit;//last no 2 then 0*10+2=2 then 7; 2*10=7;20+7=27
			
			num=num/10;//aa divide kari ne quotient lese
		}
		System.out.print("rev no.:"+rev);
	}

}
