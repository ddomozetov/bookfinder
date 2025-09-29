package tema10;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader myReader = new BufferedReader(new InputStreamReader(System.in));

        // Избор на типа хранилище (In-Memory или Database)
        System.out.println("Choose repository type:");
        System.out.println("1 : In-Memory Repository / 2 : Database Repository");
        int choice = Integer.parseInt(myReader.readLine());

        BookRepository bookRepository;

        // Инициализация на съответния вид хранилище
        if (choice == 1) {
            bookRepository = new InMemoryBookRepository();
            System.out.println("In-Memory Repository :");
        } else {
            bookRepository = new DatabaseBookRepository();
            System.out.println("Database Repository : \n");
        }

        while (true) {
            // Показване на меню за избор на действие
            System.out.println("Choose what to do");
            System.out.println("1 - Add a book");
            System.out.println("2 - Search by title");
            System.out.println("3 - Search by author");
            System.out.println("4 - Remove a book");
            System.out.println("5 - Print all books");
            System.out.println("6 - Exit");

            int action = Integer.parseInt(myReader.readLine());

            switch (action) {
                case 1:
                    // Добавяне на книга
                    System.out.println("Enter ISBN:");
                    String isbn = myReader.readLine();
                    System.out.println("Enter title:");
                    String title = myReader.readLine();
                    System.out.println("Enter author:");
                    String author = myReader.readLine();
                    System.out.println("Enter year published:");
                    int year = Integer.parseInt(myReader.readLine());

                    // Създаване на нова книга и добавянето ѝ в хранилището
                    Book newBook = new Book(isbn, title, author, year);
                    bookRepository.addBook(newBook);
                    System.out.println("Book added successfully\n");
                    break;

                case 2:
                    // Търсене на книга по заглавие
                    System.out.println("Enter title to search:");
                    String searchTitle = myReader.readLine();
                    List<Book> booksByTitle = bookRepository.findBookByTitle(searchTitle);
                    if (booksByTitle.isEmpty()) {
                        System.out.println("No books found.");
                    }
                    break;

                case 3:
                    // Търсене на книга по автор
                    System.out.println("Enter author to search:");
                    String searchAuthor = myReader.readLine();
                    List<Book> booksByAuthor = bookRepository.findBookByAuthor(searchAuthor);
                    if (booksByAuthor.isEmpty()) {
                        System.out.println("No books found.");
                    }
                    break;

                case 4:
                    // Изтриване на книга по ISBN
                    System.out.println("Enter ISBN to remove:");
                    String removeIsbn = myReader.readLine();
                    bookRepository.removeBook(removeIsbn);
                    System.out.println("Book removed successfully.");
                    break;

                case 5:
                    // Принтиране на всички книги
                    System.out.println("All books:");
                    List<Book> allBooks = bookRepository.getBooks();
                    for (Book book : allBooks) {
                        System.out.println(book.getIsbn() + " - " + book.getTitle() + " by " + book.getAuthor());
                    }
                    break;

                case 6:
                    // Изход от програмата
                    System.out.println("Exiting program...");
                    return;

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }
}
