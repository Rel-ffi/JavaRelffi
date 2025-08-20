package Vehicle;

public class Vehicle {
    private String brand;
    private Double power;
    private Driver driver;
    private int price;

    public Vehicle(String brand, Double power, Driver driver, int price) {
        this.brand = brand;
        this.power = power;
        this.driver = driver;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPower() {
        return power;
    }

    public void setPower(double power) {
        this.power = power;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "brand='" + brand + '\'' +
                ", power=" + power +
                ", driver=" + driver +
                ", price=" + price +
                '}';
    }
}
