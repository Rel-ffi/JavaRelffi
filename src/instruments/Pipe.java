package instruments;

public class Pipe implements Instrument {
    private int diameter;

    @Override
    public void play() {
        System.out.println(diameter + "-inch acoustic pipe");
    }

    public Pipe(int diameter) {
        this.diameter = diameter;
    }

    public int getDiameter() {
        return diameter;
    }

    public void setDiameter(int diameter) {
        this.diameter = diameter;
    }

    @Override
    public String toString() {
        return "Pipe{" +
                "diameter=" + diameter +
                '}';
    }
}
