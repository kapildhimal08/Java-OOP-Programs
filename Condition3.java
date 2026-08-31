
import java.util.Scanner;

public class Condition3 {
    public static  void main(String[] args){
         try (Scanner input= new Scanner(System.in)) {
        System.out.println(" enter a number between 1 to 8");
    int number =input.nextInt();
    switch(number){
case 1:
    System.out.println("Kathmandu ");
    break;

    case 2:
        System.out.println("Pokhara ");
        break;

        case 3:
            System.out.println("Chitwan ");
            break;

            case 4:
            System.out.println("Lumbini");
            break;

            case 5:
                System.out.println("Jhapa");
                break;

                case 6:
                    System.out.println("Mustang ");
                    break;
                    
                    case 7:
                        System.out.println("Dolpha ");
                        break;

                        case 8 :
                            System.out.println("Rolpha");
                            break ;
                            default:

                            System.out.println("Invalid number !Please enter a valid number ");


    
    }
    }
}
}