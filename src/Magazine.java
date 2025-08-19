public class Magazine extends Book implements Printable {

    @Override
    public void print() {
        System.out.println("Some body of magazine" );
    }

    public Magazine(int id, String title, int price) {
        super(id, title, price);
    }

}
