public class  ChildImplement implements InterfaceP1 , InterfaceP2{

 @Override
    public void sum(){
        System.out.println(" sum method");
    }
    @Override
     public void sub(){
        System.out.println(" sub method");
    }
    @Override
    public void mul(){
        System.out.println(" mul method");
    }
    public static void main(String[] args) {
    ChildImplement cp = new ChildImplement();
    cp.sum();
    cp.sub();
    cp.mul();
}    
}
