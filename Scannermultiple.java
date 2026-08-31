import java.util.Scanner;

public class Scannermultiple {  
      public static void main(String[] args) {
        try (Scanner s1 = new Scanner(System.in)) {
            System.out.println("Enter first number :");
            int a = s1.nextInt();
            System.out.println("Enter second number :");
            int b = s1.nextInt();
            int multiple= a * b;
            System.out.println(" Multiple is :" + multiple);
        }
    }
}

    

