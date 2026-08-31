import java.util.Scanner;

public class MathOperations {

    public static void performOperations() {
        try (Scanner s1 = new Scanner(System.in)) {
            System.out.print("Enter first number : ");
            int a = s1.nextInt();
            
            System.out.print("Enter second number : ");
            int b = s1.nextInt();
            
            int add = a + b;
            int sub = a - b;
            int multiple = a * b;
            int divide = b != 0 ? a / b : 0;
            
            System.out.println("\n--- Results ---");
            System.out.println("Addition is : " + add);
            System.out.println("Sub is      : " + sub);
            System.out.println("Multiple is : " + multiple);
            if (b != 0) {
                System.out.println("Division is : " + divide);
            } else {
                System.out.println("Division is : undefined (division by zero)");
            }
        }
    }
}

