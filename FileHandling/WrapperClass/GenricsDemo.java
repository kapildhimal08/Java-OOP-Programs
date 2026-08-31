class Demo<T> {
    T value;

    Demo(T value) {
        this.value = value;
    }

    void display() {
        System.out.println("Value: " + value);
    }
}

public class GenricsDemo {
    public static void main(String[] args) {

        Demo<Integer> d1 = new Demo<>(100);
        d1.display();

        Demo<String> d2 = new Demo<>("Hello Java");
        d2.display();

        Demo<Double> d3 = new Demo<>(25.5);
        d3.display();
    }
}