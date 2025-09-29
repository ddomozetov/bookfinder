package tema10;

import java.util.List;

public interface BookRepository {
    void addBook(Book book);
    List<Book> getBooks();
    void removeBook(String isbn);
    List<Book> findBookByTitle(String title);
    List<Book> findBookByAuthor(String author);
    // Търсене на книга по ISBN
    Book findBookByIsbn(String isbn);

    // Актуализиране на книга
    void updateBook(Book updatedBook);
}
