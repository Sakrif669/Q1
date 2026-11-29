public class DriverProgram {
    public static void main(String[] args) {
        LibraryItem[] items = {
            new Book("B001", "Den Brown", "Inferno", 572),
            new CD("C001", "Nirvana", "Nevermind", 12)
        };

        for (LibraryItem item : items) {
            item.displayDetails();

            if (item instanceof LoanItem) {
                LoanItem loanItem = (LoanItem) item;
                System.out.printf("Loan price: €%.2f%n",
                        loanItem.calculatePrice());
            }
        }
    }
}
