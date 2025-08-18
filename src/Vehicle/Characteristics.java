package Vehicle;

public class Characteristics {
    private String color;
    private int power;

    public Characteristics(String color, int power) {
        this.color = color;
        this.power = power;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    @Override
    public String toString() {
        return "{" +
                "color='" + color + '\'' +
                ", power=" + power +
                '}';
    }
}
