public class Rectangle implements INterfaceShape1 {
    public float length = 5.0f;
    public float breadth = 10.0f;
    @Override
    public void area(){
        System.out.println("Area of Rectangle: " + (length * breadth));
    }
    @Override
    public void perimeter(){
        System.out.println("Perimeter of Rectangle: " + (2 * (length + breadth)));
    }
    public static void main(String[]args){
        Rectangle R = new Rectangle();
        R.area();
        R.perimeter();
    }
    
}
