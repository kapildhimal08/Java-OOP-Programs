public class NestedClassExample {
    String outerfield = "Outer Field";

    class InnerClass {
        void display() {
            System.out.println("Accessing: " + outerfield);
        }
    }

    public static void main(String[] args) {

        NestedClassExample n = new NestedClassExample();
        InnerClass i = n.new InnerClass();
        i.display();

    }
}
