package Hw1;

public class Book {
    private String title;
    private String description;
    private int pages;

    public Book(String title, String description, int pages) {
        this.title = title;
        this.description = description;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

//    @Override
//    public String toString() {
//        return "Book{" +
//                ", title='" + title + '\'' +
//                ", description='" + description + '\'' +
//                ", pages=" + pages +
//                '}';
//    }
}
