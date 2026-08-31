import java.util.Scanner;
public class TestAgeException {

    public void validateAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be greater than 18");
        }

        System.out.println("Valid Age");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        TestAgeException t = new TestAgeException();

        try {
            t.validateAge(age);
        }
        catch (InvalidAgeException e) {
            System.out.println("Exception occurred: " + e);
        }

        sc.close();
    }
}

