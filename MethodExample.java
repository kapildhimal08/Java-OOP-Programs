import java.util.Scanner;

public class MethodExample {
    public void add() {
        int sum = 10 + 20;
        System.out.println("Sum is: " + sum);
    }

    public void add1(int a, int b) {
        int sum = a + b;
        System.out.println("Sum with parameter: " + sum);
    }

    public int addReturn(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)){

        System.out.print("Enter first number: ");
        int x = sc.nextInt();
        System.out.print("Enter second number: ");
        int y = sc.nextInt();

        MethodExample ex1 = new MethodExample();
        ex1.add();
        ex1.add1(x, y);
        int k = ex1.addReturn(x, y);
        System.out.println("Sum with return data is " + k);

    
    }
}
}
