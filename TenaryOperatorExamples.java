    

public class TenaryOperatorExamples {
    public static void main(String[] args) {
        int a = 10, b = 20, number = 15;
        int max = (a > b) ? a : b;
        System.out.println("Max: " + max + ", " + number + " is " + ((number % 2 == 0) ? "Even" : "Odd"));
    }
}