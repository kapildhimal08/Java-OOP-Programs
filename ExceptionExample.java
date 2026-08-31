public class ExceptionExample {
    int a =10;
    int b =0;
    public void calc(){
        int sum =a+b;
        System.out.println("Sum is: " + sum);
        try{
            int div = a/b;
            System.out.println("Division is: " + div);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }finally{
            System.out.println("finallyblock isexecuted.");

        }
        int mul = a*b;
        System.out.println("Multiplication is: " + mul);
    }
    public static void main(String[] args) {
        ExceptionExample o = new ExceptionExample();
        o.calc();
    }
}
