package Typecasting;
import java.util.*;

public class Circle {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your radius");
		 double radius = sc.nextDouble();
		 final double pi=3.14;
		 double area=pi*radius*radius;
		 double circum=2*pi*radius;
		 System.out.println("the area of circle is:"+area);
		 System.out.println("The circumference of circle is:"+circum);

	}

}
