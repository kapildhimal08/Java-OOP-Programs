public class Circle implements INterfaceShape1 {
    public float radius = 7.0f;
    public float pi = 3.14f;
   
    @Override
    public void area(){
        System.out.println("Area of Circle: " + (pi * radius * radius));
    }
    @Override
    public void perimeter(){
        System.out.println("Perimeter of Circle: " + (2 * pi * radius));
    }
    public static void main(String[]args){
        Circle C = new Circle();
        C.area();
        C.perimeter();
    }
   
} 

