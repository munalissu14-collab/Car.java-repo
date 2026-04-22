public class Car {
    String brand;
    String color;
    int speed;

    void drive() {
        System.out.println(brand + " is driving");
    }

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.brand = "Honda";
        myCar.color = "Red";
        myCar.speed = 120;
        myCar.drive();
        System.out.println("brand: " + myCar.brand);
        System.out.println("color: " + myCar.color);
        System.out.println("speed: " + myCar.speed);
    }
}
