public class Whileloopexamples {
    public static void main(String[] args){
        int sum = 0;
        int i = 2;
        while (i <= 100) {
            sum = sum + i;
            System.out.println("Current value of i: " + i);
            i = i + 2;
        }
        System.out.println("The value of sum is: " + sum);
    }
}
