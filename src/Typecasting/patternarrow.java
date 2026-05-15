package Typecasting;

public class patternarrow {

	public static void main(String[] args) {
		int n = 3;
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
  	      if(i==2 || i==3 || i==4) {
  	    	  for(int j=1;j<=3;j++) {
  	    		  System.out.print("*");
  	    	  }
  	    	  
  	      }
  	      else {
  	    	  for(int j=1;j<=3;j++) {
  	    		  System.out.print(" ");
  	    	  }
  	      }
  	      for(int j=1;j<=star;j++) {
  	    	  System.out.print("*");
  	      }

  	      System.out.println();
  	  
  	  }

	}

}
  