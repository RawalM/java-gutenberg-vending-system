import java.util.List;
import java.util.ArrayList;

public class VendingMachine {
    private List<Book> shelf; // List of books available in the vending machine
    private double locationFactor; // Location factor affecting book prices
    private int cassette; // Total amount of money inserted into the vending machine
    private int safe; // Total amount of money stored securely
    private String password; // Password required for certain operations
    
    /**
     * Constructor method for VendingMachine.
     * @param locationFactor The location factor affecting book prices.
     * @param password       The password required for certain operations.
     */
    public VendingMachine(double locationFactor, String password) {
        this.locationFactor = locationFactor;
        this.password = password;
        this.shelf = new ArrayList<>();
        this.cassette = 0;
        this.safe = 0;
    }

    // Accessor Methods

    /**
     * Gets the total amount of money in the cassette.
     * @return The total amount of money in the cassette.
     */
    public int getCassette() {
        return this.cassette;
    }

    /**
     * Inserts a coin into the vending machine.
     * @param coin The denomination of the coin to be inserted.
     * @throws IllegalArgumentException if the coin denomination is invalid.
     */
    public void insertCoin(int coin) {
        if (coin != 1 && coin != 2 && coin != 5 && coin != 10 && coin != 20 && coin != 50 && coin != 100 && coin != 200) {
            throw new IllegalArgumentException("Invalid Coin Denomination");
        }
        this.cassette = this.cassette + coin;
    }

    /**
     * Cancels the transaction and returns the amount of money in the cassette to the user.
     * @return The amount of money returned to the user.
     */
    public int cancel() {
        int orgCassette = this.cassette;
        this.cassette = 0;
        return orgCassette;
    }

    /**
     * Restocks the vending machine with books.
     *
     * @param books    The list of books to be restocked.
     * @param password The password required for the restock operation.
     * @throws InvalidPasswordException if the password is invalid.
     */
    public void restock(List<Book> books, String password) {
        if (!password.equals(this.password)) {
            throw new InvalidPasswordException("Invalid Password for Restock Operation");
        }
        this.shelf.addAll(books);
    }

    /**
     * Empties the safe and returns the amount of money stored securely.
     * @param password The password required for the empty safe operation.
     * @return The amount of money retrieved from the safe.
     * @throws InvalidPasswordException if the password is invalid.
     */
    public int emptySafe(String password) {
        if (!password.equals(this.password)) {
            throw new InvalidPasswordException("Invalid Password for EmptySafe Operation");
        }
        int orgSafe = this.safe;
        this.safe = 0;
        return orgSafe;
    }

    /**
     * Retrieves the catalogue of books available in the vending machine.
     * @return The catalogue of books available in the vending machine.
     */
    public List<String> getCatalogue() {
        List<String> catalogue = new ArrayList<>();
        for (Book book : this.shelf) {
            catalogue.add(book.toString());
        }
        return catalogue;
    }

    /**
     * Retrieves the price of a book at the specified index.
     * @param index The index of the book in the shelf.
     * @return The price of the book at the specified index.
     * @throws IndexOutOfBoundsException if the index is invalid.
     */
    public int getPrice(int index) {
        if (index < 0 || index >= this.shelf.size()) {
            throw new IndexOutOfBoundsException("Invalid Book Index");
        }
        Book book = this.shelf.get(index);
        double price = (book.getPages()) * (this.locationFactor);
        int roundPrice = (int) Math.ceil(price);
        return roundPrice;
    }

    /**
     * Buys a book at the specified index and deducts the price from the cassette.
     * @param index The index of the book to be bought.
     * @return The book bought by the user.
     * @throws IndexOutOfBoundsException if the index is invalid.
     * @throws CassetteException         if there are insufficient funds in the cassette.
     */
    public Book buyBook(int index) {
        if (index < 0 || index >= this.shelf.size()) {
            throw new IndexOutOfBoundsException("Invalid Book Index");
        }
        Book book = this.shelf.get(index);
        int price = getPrice(index);
        if (price > this.cassette) {
            throw new CassetteException("Insufficient Funds");
        }
        this.cassette = this.cassette - price;
        this.safe = this.safe + price;
        return this.shelf.remove(index);
    }
}
