package Typecasting;

public class Primeornot {

	public static void main(String[] args) {
		int num=13;
		int count=0;//koi pann no. na factors half sudhij hoy etle mota num mate n/2
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				count++;
			}
		
		}
		if(count==0) {
			System.out.print("prime no.");
		}else {
			System.out.print("not prime");
		}

	}

}
