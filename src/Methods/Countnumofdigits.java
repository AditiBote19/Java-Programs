package Methods;
import java.util.*;

public class Countnumofdigits {

	public static void main(String[] args) {
		//count number of digits in number
		int num=12345;
		int total=digitcounter(num);
         System.out.print(total);
	}
	public static int digitcounter(int num) {
		int count=0;
		while(num>0) {
			count++;
			num/=10;
			
		}
		return count;
	}

}
