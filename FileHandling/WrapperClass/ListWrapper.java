
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListWrapper {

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

        }
        System.out.println("Using Integers");
        Iterator<Integer> it =l1.iterator();

         while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}



    

