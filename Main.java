class Car {
    String brand;
    String color;

    public Car(String carBrand, String carColor) {
        brand = carBrand;
        color = carColor;
    }

    public void displayDetails() {
        System.out.println("This is a " + color + " " + brand + ".");
    }
}

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", "Red");
        myCar.displayDetails();
    }
}