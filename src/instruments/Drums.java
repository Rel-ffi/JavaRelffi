package instruments;

public class Drums implements Instrument {
    private int size;

    @Override
    public void play() {
        System.out.println(size + "-inch acoustic drums");
    }

    public Drums(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    @Override
    public String toString() {
        return "Drums{" +
                "size=" + size +
                '}';
    }
}
