package tema10;

import java.util.ArrayList;
import java.util.List;

//  Клас InMemoryBookRepository реализира интерфейса BookRepository и съхранява книги в паметта, с list.
public class InMemoryBookRepository implements BookRepository {

    // Списък за съхранение на книги в паметта
    private List<Book> books;

    //Конструктор, който инициализира списъка от книги.

    public InMemoryBookRepository(){
        books = new ArrayList<>();
    }

    //метод за показване на книги
    public List<Book> getBooks(){
        return books;
    }
    //метод за добавяне на книга

    public void addBook(Book book) {
        try {
            String thisISBN = book.getIsbn();
            for (Book b : books) {
                if (b.getIsbn().equals(thisISBN)) {  // проверка дали има повтарящи и даване на грешка
                    throw new ISBN_Exception();
                }
            }
            books.add(book); // ако няма грешка всичко продължава
            System.out.println("Book added successfully.");
        } catch (ISBN_Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //    /**
//     * Метод за премахване на книга по нейната ISBN стойност.
    public void removeBook(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getIsbn().equals(isbn)) {
                books.remove(i); //  Remove the book
                System.out.println("Book removed successfully.");
                return; // направо излиза от метода и кода продължава
            }
        }

        // ако се стигне до тук се дава грешка
        try {
            throw new Unexistent();
        } catch (Unexistent e) {
            System.out.println(e.getMessage());
        }
    }


    //метод , който търси книга по заглавие
    public List<Book> findBookByTitle(String title) {
        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                result.add(book);
            }
        }

        if (result.isEmpty()) {
            System.out.println("Няма намерени книги от автор: " + title);
        } else {
            System.out.println("Търсене на книги от " + title + ":");
            for (Book book : result) {
                System.out.println("Автор : " + book.getAuthor() + " Залглавие : " + book.getTitle());
            }
        }
        return result;
    }



    //метод , който търси книга по автор
    public List<Book> findBookByAuthor(String author) {
        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }

        if (result.isEmpty()) {
            System.out.println("Няма намерени книги от автор: " + author);
        } else {
            System.out.println("Търсене на книги от " + author + ":");
            for (Book book : result) {
                System.out.println("Автор : " + book.getAuthor() + " Залглавие : " + book.getTitle());
            }
        }
        return result;
    }

    // Метод за намиране на книга по ISBN
    public Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null; // Връща null, ако не е намерена книга
    }

    // Метод за редактиране на книга
    public void updateBook(Book updatedBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getIsbn().equals(updatedBook.getIsbn())) {
                books.set(i, updatedBook);
                System.out.println("Book updated successfully.");
                return;
            }
        }
        System.out.println("Book with ISBN " + updatedBook.getIsbn() + " not found.");
    }


}
