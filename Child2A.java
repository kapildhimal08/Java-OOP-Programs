public class Child2A extends Parent2A {
    public String name ="Sanney";
    
     public void display(){
        System.out.println("Name: " + super.name);
        System.out.println("Age: " + super.age);
        System.out.println(" Child Name: " + this.name);
     }
     public static void main(String[] args) {
        Child2A child =new Child2A();
        child.display();
     }
    }