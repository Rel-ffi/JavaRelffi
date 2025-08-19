package instruments;

public class Guitar implements Instrument{
    private int strings;

    @Override
    public void play() {
        System.out.println(strings + "-string acoustic guitar");
    }

    public Guitar(int strings) {
        this.strings = strings;
    }

    public int getStrings() {
        return strings;
    }

    public void setStrings(int strings) {
        this.strings = strings;
    }

    @Override
    public String toString() {
        return "Guitar{" +
                "strings=" + strings +
                '}';
    }
}
