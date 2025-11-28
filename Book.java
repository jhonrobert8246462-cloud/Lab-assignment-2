public class Book {
    // Private instance variables
    private String title;
    private String author;
    private double price;

    // Constructor
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Getter and Setter for title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        } else {
            System.out.println("Invalid title. It cannot be empty.");
        }
    }

    // Getter and Setter for author
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author != null && !author.trim().isEmpty()) {
            this.author = author;
        } else {
            System.out.println("Invalid author name. It cannot be empty.");
        }
    }

    // Getter and Setter for price
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price. It cannot be negative.");
        }
    }

    // Method to apply discount
    public void applyDiscount(double percentage) {
        if (percentage >= 0 && percentage <= 100) {
            double discountAmount = (price * percentage) / 100;
            price -= discountAmount;
            System.out.println("Discount of " + percentage + "% applied. New price: " + price);
        } else {
            System.out.println("Invalid discount percentage. Must be between 0 and 100.");
        }
    }

    // Method to display book details
    public void displayInfo() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
    }

    // Main method to test the Book class
    public static void main(String[] args) {
        Book b1 = new Book("The Silent Patient", "Alex Michaelides", 1200.0);

        b1.displayInfo();
        System.out.println();

        b1.applyDiscount(15);  // Apply 15% discount
        b1.applyDiscount(105); // Invalid discount

        System.out.println();
        b1.displayInfo();
    }
}
