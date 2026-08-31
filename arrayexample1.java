public class arrayexample1 {
    public static void main(String[] args){
        int[] a1 = new int[5];
        a1[0]=10;
        a1[1]=20;
        a1[2]=30;
        a1[3]=40;
        a1[4]=50;

        for (int i:a1){
            System.out.println(i);
        }
        /*for (int i=0;i<=a1.length-1;i++){
            System.out.println(a1[i]);
        }*/
    }
}  

