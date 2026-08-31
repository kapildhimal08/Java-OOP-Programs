 import java.util.Scanner;

public class MethodMultiply{
    public void add() {
        int multiply = 10 + 20;
        System.out.println("Multiply is: " + multiply);
    }

    public void multiply1(int a, int b){
        int multiply = a * b;
        System.out.println(" multiply with parameter:" + multiply);
    }

    public int multiplyReturn(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)){

        System.out.print("Enter first number: ");
        int x = sc.nextInt();
        System.out.print("Enter second number: ");
        int y = sc.nextInt();

        MethodMultiply ex1 = new MethodMultiply();
        ex1.add();
        ex1.multiply1(x, y);
        int z = ex1.multiplyReturn(x, y);
        System.out.println("multiply with return data is " + z);

        sc.close();
    }
}
}
    
