package Methods;

public class Npr {

	public static void main(String[] args) {
		//calculate the npr=n!/(n-r)!
	    int r=4;
		int n=7;
		
		System.out.print(result(n,r));

	}
	public static long fact( int n) {
		long fact=1;
		int i=1;
		while(i<=n) {
			fact=i*fact;
			i++;
		}
		return fact;
		
	}
	public static long result(int n,int r) {
		long nfact=fact(n);
		long nrfact=fact(n-r);
		long result=nfact/nrfact;
		return result;
		
	}

}
