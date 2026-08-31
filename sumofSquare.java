import java.util.Scanner;
public class sumofSquare {
    public static void main(String[] args ){
    try( Scanner sc = new Scanner(System.in)){
        System.out.println("Enter the number of terms: ");
        int n = sc.nextInt();
        int square=0;
        int cube =0;
        for (int i =1;i<=n;i++){
            square = square + (i*i);
            cube = cube + (i*i*i);
        }
        System.out.println("Sum of squares: " + square);
        System.out.println("Sum of cubes: " + cube);
    }
}
}
