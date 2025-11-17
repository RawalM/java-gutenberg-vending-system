public class Book {
    // Fields to store book details
    private String title;
    private String author;
    private String content;
    private int edition;

    /**
     * Constructor for creating a Book object.
     * @param t Title of the book.
     * @param a Author of the book.
     * @param c Content of the book.
     * @param e Edition of the book.
     */
    public Book(String t, String a, String c, int e) {
        this.title = t;
        this.author = a;
        this.content = c;
        this.edition = e;
    }

    /**
     * Accessor method to retrieve the title of the book.
     * @return The title of the book.
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * Accessor method to retrieve the author of the book.
     * @return The author of the book.
     */
    public String getAuthor() {
        return this.author;
    }

    /**
     * Accessor method to retrieve the content of the book.
     * @return The content of the book.
     */
    public String getContent() {
        return this.content;
    }

    /**
     * Accessor method to retrieve the edition of the book.
     * @return The edition of the book.
     */
    public int getEdition() {
        return this.edition;
    }

    /**
     * Method to calculate the number of pages in the book.
     * @return The estimated number of pages in the book.
     */
    public int getPages() {
        double number = this.content.length() / 750;
        int numberRound = (int) Math.ceil(number);
        return numberRound;
    }

    /**
     * Overridden toString method to represent Book object as a string.
     * @return A string representation of the Book object.
     */
    @Override
    public String toString() {
        return "Title: " + this.title + "\n" +
               "Author: " + this.author + "\n" +
               "Edition: " + this.edition + "\n";
    }
}
