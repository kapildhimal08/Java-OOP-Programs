public class CastingExample {
    public static void main(String[] args) {
        // Widening - automatically done
        int num = 10;
        double d = num;
        System.out.println("int to double: " + d);

        // Narrowing - explicit casting needed
        double d2 = 9.8;
        int num2 = (int) d2;
        System.out.println("double to int: " + num2);
    }
}