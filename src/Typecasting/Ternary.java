package Typecasting;
import java.util.Scanner;

public class Ternary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age =15;

        String result = (age >= 13 && age <= 19) 
                        ? "Person is a Teenager" 
                        : "Person is not a Teenager";

        System.out.println(result);

        sc.close();
    }
}