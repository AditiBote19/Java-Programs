package Typecasting;

public class Pattern8 {

    public static void main(String[] args) {
    	  int n = 5;
    	  int star = 0;

    	  for(int i = 1; i <= 2 * n - 1; i++) {

    	      if(i <= n) {
    	          star++;
    	      }
    	      else {
    	          star--;
    	      }

    	      for(int j = 1; j <= n; j++) {

    	          if(j <= n - star) {
    	              System.out.print(" ");
    	          }
    	          else {
    	              System.out.print("*");
    	          }
    	      }

    	      System.out.println();
    	  }
    	
    }
}
/*  */