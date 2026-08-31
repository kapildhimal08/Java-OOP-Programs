
class Calculator {
    int multiply (int a, int b){
        return a * b;
    }
    int multiply ( int a ,int b ,int c){
        return a * b * c;

    }
    double multiply ( double a , double b){
        return a * b ;
    }
}
    public class overflowingexp{
        public static void main(String[] args){
            Calculator calc = new Calculator ();
            System.out.println(calc.multiply(5,6));
            System.out.println(calc.multiply(5,6,7));
            System.out.println(calc.multiply(6.9,5.5));

        }

    }
     


