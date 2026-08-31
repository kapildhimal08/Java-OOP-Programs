public class TestForHearchial {
    public static void main(String[] args) {
        // Child1A c = new Child1A();
        Child1A c1 = new Child1A();
        c1.showParent();
        c1.showChild1A();

        Child1B c2 = new Child1B();
        c2.showParent();
        c2.showChild1B();
    }
}
