public class ArrayStringGreatest {
    public static void main(String[] args){ 
int  s[] = new int [5];
        s[0]=56;
        s[1]=78;
        s[2]=90;
        s[3]=45;
        s[4]=23;  
        int la=s[0];


        for (int i:s){
            System.out.println(i);
        }
        s[2]=100 ;
        System.out.println("After changing the value at index s[2]:");
        for (int i:s){
            System.out.println(i);
        }
        for (int i=0;i<=s.length-1;i++){
            if (s[i]>la){
                la=s[i];
            }
        }
        System.out.println("The greatest number in the array is: "+la);
            

    }

}

