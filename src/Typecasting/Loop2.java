package Typecasting;

public class Loop2 {

	public static void main(String[] args) {
		int i=1345;
		int sum=0;
		while(i>0) {
			int digit=i%10;
			sum=sum+digit;
			i=i/10;
				
		}
		System.out.println("the sum of digits:"+sum);

	}

}
