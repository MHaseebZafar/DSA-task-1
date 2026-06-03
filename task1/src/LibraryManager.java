import java.util.TreeSet;

class LibraryManager {
    private TreeSet<String> books = new TreeSet<>();

    public void addBook(String title) {
        books.add(title);
    }

    public void removeBook(String title) {
        books.remove(title);
    }

    public boolean isBookAvailable(String title) {
        return books.contains(title);
    }

    public void displayAllBooks() {
        System.out.println(books);
    }

    public void findBooksStartingWith(char letter) {
        for (String book : books) {
            if (book.startsWith(String.valueOf(letter))) {
                System.out.println(book);
            }
        }
    }
}