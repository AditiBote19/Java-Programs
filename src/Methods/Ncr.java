package Methods;

public class Ncr {

	public static void main(String[] args) {

        int n = 5;
        int r = 2;

        System.out.println(nCr(n, r));

	}
	public static long fact(int n) {
        long fact = 1;
        long i = 1;

        while (i <= n) {
            fact = fact * i;
            i++;
        }

        return fact;
    }
	 static long nCr(int n, int r) {

	        long nfact = fact(n);
	        long rfact = fact(r);
	        long nrfact = fact(n - r);

	        long result = nfact / (rfact * nrfact);

	        return result;
	    }

}
