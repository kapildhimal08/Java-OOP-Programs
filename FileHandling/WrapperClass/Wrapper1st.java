import java.util.*;
public class Wrapper1st {
    public static void main(String[] args) {
        
        Map<Integer, String> m = new HashMap<>();
        m.put(1,"Kapil");
        m.put(2,"Talipa");
        m.put(2,"Dhimal");
        for(Map.Entry<Integer,String> a : m.entrySet()) {

        
        System.out.println("Key: " + a.getKey()+ " Value:"+a.getValue());
        }

    }
    
}
