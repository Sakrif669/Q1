public class CD extends LibraryItem implements LoanItem {
    private String band;
    private String title;
    private int numTracks;

    public CD(String ID, String band, String title, int numTracks) {
        super("CD", ID);
        this.band = band;
        this.title = title;
        this.numTracks = numTracks;
    }

    @Override
    public double calculatePrice() {
        return 1.50 + (numTracks * 0.05);
    }
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Title: " + title + ", Band: " + band
                + ", Tracks: " + numTracks);
    }
}
