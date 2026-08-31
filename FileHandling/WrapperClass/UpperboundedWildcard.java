import java.util.Arrays;
import java.util.List;

class UpperboundedWildcard {

    public static void printList(List<? extends Number> list) {
        for (Number n : list) {
            System.out.println(n);
        }
    }

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 30);

        List<Double> decimals = Arrays.asList(10.5, 20.5, 30.5);

        printList(numbers);
        printList(decimals);
    }
}