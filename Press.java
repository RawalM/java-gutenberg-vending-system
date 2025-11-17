import java.io.*;
import java.util.*;

public class Press {
    private Map<String, Integer> edition; // Map to store the current edition of each book
    private Map<String, List<Book>> shelf; // Map to store the shelves of books
    private int shelfSize; // Maximum size of each shelf

    /**
     * Constructor to initialize Press object.
     * @param pathToBookDir Path to the directory containing book files.
     * @param shelfSize Maximum size of each shelf.
     */
    public Press(String pathToBookDir, int shelfSize) {
        this.shelfSize = shelfSize;
        this.shelf = new HashMap<>();
        this.edition = new HashMap<>();

        // Populate shelf and edition maps with existing books in the directory
        File folder = new File(pathToBookDir);
        File[] listOfFiles = folder.listFiles();
        if (listOfFiles != null) {
            for (File currentFile : listOfFiles) {
                if (currentFile.isFile() && currentFile.getName().endsWith(".txt")) {
                    String bookID = currentFile.getName().substring(0, currentFile.getName().lastIndexOf('.'));
                    this.shelf.put(bookID, new ArrayList<>());
                    this.edition.put(bookID, 0);
                }
            }
        }
    }

    /**
     * Method to print the content of a book.
     * @param bookID The ID of the book to be printed.
     * @param edition The edition of the book to be printed.
     * @return Book object containing title, author, and content.
     * @throws IOException If an I/O error occurs.
     */
    protected Book print(String bookID, int edition) throws IOException {
        File currentFile = new File(bookID + ".txt");
        if (!currentFile.exists()) {
            throw new IllegalArgumentException("BookID not found!");
        }

        BufferedReader reader = new BufferedReader(new FileReader(currentFile));
        String line;
        StringBuilder fileContent = new StringBuilder();
        String title = null;
        String author = null;
        boolean headerFinished = false;

        while ((line = reader.readLine()) != null) { 
            if (!headerFinished) {
                if (line.startsWith("***START OF")) {
                    headerFinished = true;
                } else if (line.startsWith("Title: ")) {
                    title = line.substring(7);
                } else if (line.startsWith("Author: ")) {
                    author = line.substring(8);
                }
            } else {
                fileContent.append(line).append("\n");
            }
        }
        reader.close();

        if (title == null || author == null) {
            throw new IOException("Invalid book content format");
        }

        return new Book(title, author, fileContent.toString(), edition);
    }

    /**
     * Method to get the list of book IDs available in the press.
     * @return List of book IDs.
     */
    public List<String> getCatalogue() {
        return new ArrayList<>(this.shelf.keySet());
    }

    /**
     * Method to request books from the press.
     * @param bookID The ID of the book to be requested.
     * @param amount The number of books to be requested.
     * @return List of requested books.
     */
    public List<Book> request(String bookID, int amount) {
        if (!this.shelf.containsKey(bookID)) {
            throw new IllegalArgumentException("BookID not found!");
        }

        List<Book> books = new ArrayList<>();
        List<Book> bookQueue = this.shelf.get(bookID);

        while (amount > 0) {
            if (bookQueue.isEmpty()) {
                try {
                    Book newBook = print(bookID, this.edition.get(bookID) + 1);
                    this.edition.put(bookID, this.edition.get(bookID) + 1);
                    bookQueue.add(newBook);
                } catch (IOException e) {
                    System.err.println("Error printing book: " + e.getMessage());
                    break;
                }
            }
            books.add(bookQueue.remove(0));
            amount=amount-1;
        }

        // Fill the shelf with new books if there is space
        while (bookQueue.size() < this.shelfSize) {
            try {
                Book newBook = print(bookID, this.edition.get(bookID) + 1);
                this.edition.put(bookID, this.edition.get(bookID) + 1);
                bookQueue.add(newBook);
            } catch (IOException e) {
                System.err.println("Error printing book: " + e.getMessage());
                break;
            }
        }

        return books;
    }
}
