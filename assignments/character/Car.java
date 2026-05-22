public class Car {
    private String brand;
    private int speed;
    private double fuel;

    public Car(String brand) {
        this(brand, 0);
    }

    public Car(String brand, int speed) {
        this(brand, speed, 0);
    }

    public Car(String brand, int speed, double fuel) {
        this.brand = brand == null ? "" : brand;
        this.speed = Math.max(0, speed);
        this.fuel = Math.max(0, fuel);
    }

    public void accelerate() {
        speed += 10;
    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }

    public double getFuel() {
        return fuel;
    }
}