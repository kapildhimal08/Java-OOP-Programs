import java.util.Scanner;

public class scannersub {
    
    public static void main(String[] args) {
        try (Scanner s1 = new Scanner(System.in)) {
            System.out.println("Enter first number :");
            int a = s1.nextInt();
            System.out.println("Enter second number :");
            int b = s1.nextInt();
            int sub= a-b;
            System.out.println(" Sub is :" + sub);
        }
    }
}


