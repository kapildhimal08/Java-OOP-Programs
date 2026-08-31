public class AbstractChild1A extends AbstractExample {
    @Override
    public void sum1() {
        int sum = 5+3;
        System.out.println("sum is : "+sum);
    }

    @Override
    public void sub1() {
        int sub = 5-3;
        System.out.println("sub is : "+sub);
    
    }
    public static void main(String[] args){
        AbstractExample scAbstractExample = new AbstractChild1A();
        scAbstractExample.sum();
        scAbstractExample.sum1();
        scAbstractExample.sub1();

    }
}

