package Vehicle;

public class Vehicle {
    private int id;
    private BRAND brand;
    private Characteristics characteristics;
    private int price;


    public Vehicle(int id, BRAND brand, Characteristics characteristics, int price) {
        this.id = id;
        this.brand = brand;
        this.characteristics = characteristics;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BRAND getBrand() {
        return brand;
    }

    public void setBrand(BRAND brand) {
        this.brand = brand;
    }

    public Characteristics getCharacteristics() {
        return characteristics;
    }

    public void setCharacteristics(Characteristics characteristics) {
        this.characteristics = characteristics;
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
                "id=" + id +
                ", brand=" + brand +
                ", characteristics=" + characteristics +
                ", price=" + price +
                '}';
    }
}
