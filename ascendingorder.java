public class ascendingorder {
    public static void main(String[] args) {
    int  a[] = new int [5];
        a[0] = 77;
        a[1] = 24;
        a[2] = 10;
        a[3] = 54;
        a[4] =80;

        for (int i = 0; i < a.length; i++) 
            {
            for (int j = i + 1; j < a.length; j++) 
                {
                if (a[i] > a[j]) 
                    {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }

        System.out.println("Elements in ascending order:");
        for (int i = 0; i < a.length; i++) 
            {
        System.out.println(a[i]);
        }
    }

}



