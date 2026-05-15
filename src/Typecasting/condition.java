package Typecasting;

public class condition {

	public static void main(String[] args) {
		int i=-2;
		if(i<0) {
			System.out.println("number is neg");
		}
		else if(i>=0 && i<=9) {
			System.out.println("number is one digit");
		}
		else if(i>9 && i<99){
			System.out.println("number is two digit");
		}
		else {
			System.out.println("num is more than 2");
		}

	}

}
