public class dowhile {
    
    public static void main(String[] args){
        int sum = 0;

        int i = 1;
        do {
            sum = sum + i;
            System.out.println("Current value of i: " + i);
            i = i + 2;
        } while (i <= 0);
        System.out.println("The value of sum is: " + sum);
    }
}

    

