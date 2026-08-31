
import java.util.ArrayList;
import java.util.List;

public class ListExample {

    public static void main(String[] args) {
        List<Integer> l1 = new ArrayList<>();
        l1.add(5);
        l1.add(6);
        l1.add(7);
        l1.add(8);
        l1.add(9);
        //System.out.println(11);

        for(int a : l1){
            System.out.println(a);

        }int len =l1.size();
        for(int j =0;j<len;j++){
            System.out.println(l1.get(j));
        }
    }
}
