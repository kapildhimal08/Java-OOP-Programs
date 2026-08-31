import java.util.Scanner;
public class Condition4 {
    public static void main(String[] args ) {
        try (Scanner input= new Scanner(System.in)){
            System.out.println("Enter a number: ");
            int number =input.nextInt();
            if (number >0){
                System.out.println(" the is posirive number ");
            }else {
                System.out.println(" the numbeer is negative nummber ");
            }
        }
}
}