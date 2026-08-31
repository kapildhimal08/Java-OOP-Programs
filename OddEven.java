public class OddEven {
    public static void main(String[] args){
        int k []= new int [6];
        k[0]=10;
        k[1]=21;
        k[2]=30;
        k[3]=40;
        k[4]=50;
        k[5]=60;

                int even=0;
                int odd=0;

            for (int i=0;i<k.length;i++) 
                {
                System.out.println(i);
            if(k[i]%2==0)
                {
            even=even+k[i];
        }
        else{
            odd=odd+k[i];
        }
    }
    System.out.println("Sum of even numbers: " + even);
    System.out.println("Sum of odd numbers: " + odd);
}
}
