public class Book extends LibraryItem implements LoanItem {
    private String author;
    private String title;
    private int numPages;

    public Book(String ID, String author, String title, int numPages) {
        super("Book", ID);
        this.author = author;
        this.title = title;
        this.numPages = numPages;
    }

    @Override
    public double calculatePrice() {
        return 1.00 + (numPages * 0.01);
    }
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Title: " + title + ", Author: " + author
                + ", Pages: " + numPages);
    }
}
