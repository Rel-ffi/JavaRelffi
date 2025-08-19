import instruments.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Printable> booksAndMagazine = new ArrayList<>();
        booksAndMagazine.add(new Book(1,"Java Manual",1200));
        booksAndMagazine.add(new Magazine(1,"News today",1024));
        System.out.println(booksAndMagazine);

        ArrayList<Instrument> musicalInstruments = new ArrayList<>();
        musicalInstruments.add(new Guitar(5));
        musicalInstruments.add(new Drums(11));
        musicalInstruments.add(new Pipe(7));
        for (Instrument musicalInstrument : musicalInstruments) {
            musicalInstrument.play();
        }

    }
}