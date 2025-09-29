package tema10;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseBookRepository implements BookRepository {

    // Метод за получаване на всички книги от базата данни
    public List<Book> getBooks() {
        List<Book> bookList = new ArrayList<>();
        String query = "SELECT isbn, title, author, yearPublished FROM books";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            // Обхождаме резултатите и добавяме книгите в списъка
            while (rs.next()) {
                bookList.add(new Book(
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("yearPublished")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
        return bookList;
    }

    // Метод за добавяне на нова книга в базата данни
    public void addBook(Book book) {
        String checkQuery = "SELECT COUNT(*) FROM books WHERE isbn = ?";
        String insertQuery = "INSERT INTO books (isbn, title, author, yearPublished) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
             PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {

            // Проверяваме дали ISBN вече съществува
            checkStmt.setString(1, book.getIsbn());
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            if (rs.getInt(1) > 0) {
                throw new ISBN_Exception(); // Хвърля грешка при дублиран ISBN
            }

            // Добавяне на книгата в базата
            pstmt.setString(1, book.getIsbn());
            pstmt.setString(2, book.getTitle());
            pstmt.setString(3, book.getAuthor());
            pstmt.setInt(4, book.getYearPublished());
            pstmt.executeUpdate();

        } catch (SQLException | ISBN_Exception e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }

    // Метод за премахване на книга по ISBN
    public void removeBook(String isbn) {
        String checkQuery = "SELECT COUNT(*) FROM books WHERE isbn = ?";
        String deleteQuery = "DELETE FROM books WHERE isbn = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
             PreparedStatement pstmt = conn.prepareStatement(deleteQuery)) {

            // Проверка дали книгата съществува преди изтриване
            checkStmt.setString(1, isbn);
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            if (rs.getInt(1) == 0) {
                throw new Unexistent(); // Хвърля грешка, ако ISBN не съществува
            }

            // Изтриване на книгата
            pstmt.setString(1, isbn);
            pstmt.executeUpdate();
        } catch (SQLException | Unexistent e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }

    // Метод за търсене на книги по заглавие
    public List<Book> findBookByTitle(String title) {
        List<Book> bookList = new ArrayList<>();
        String query = "SELECT isbn, title, author, yearPublished FROM books WHERE title LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + title + "%"); // Търсене на част от заглавие
            ResultSet rs = pstmt.executeQuery();

            // Четене на резултатите и добавяне в списъка
            while (rs.next()) {
                bookList.add(new Book(
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("yearPublished")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }

        // Печат на резултатите
        if (bookList.isEmpty()) {
            System.out.println("Няма намерени книги със заглавие: " + title);
        } else {
            System.out.println("Търсене на книги със заглавие: " + title);
            for (Book book : bookList) {
                System.out.println("Автор: " + book.getAuthor() + " | Заглавие: " + book.getTitle());
            }
        }
        return bookList;
    }

    // Метод за търсене на книги по автор
    public List<Book> findBookByAuthor(String author) {
        List<Book> bookList = new ArrayList<>();
        String query = "SELECT isbn, title, author, yearPublished FROM books WHERE author LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + author + "%"); // Търсене на книги с частично съвпадение по автор
            ResultSet rs = pstmt.executeQuery();

            // Добавяне на резултатите в списъка
            while (rs.next()) {
                bookList.add(new Book(
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("yearPublished")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }

        // Печат на резултатите
        if (bookList.isEmpty()) {
            System.out.println("Няма намерени книги от автор: " + author);
        } else {
            System.out.println("Търсене на книги от автор: " + author);
            for (Book book : bookList) {
                System.out.println("Автор: " + book.getAuthor() + " | Заглавие: " + book.getTitle());
            }
        }
        return bookList;
    }
    // Метод за търсене на книга по ISBN
    @Override
    public Book findBookByIsbn(String isbn) {
        String query = "SELECT isbn, title, author, yearPublished FROM books WHERE isbn = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, isbn);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Book(
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("yearPublished")
                );
            } else {
                System.out.println("Книга с ISBN " + isbn + " не е намерена.");
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
        return null;
    }

    // Метод за редактиране на книга в базата данни
    public void updateBook(Book updatedBook) {
        String checkQuery = "SELECT COUNT(*) FROM books WHERE isbn = ?";
        String updateQuery = "UPDATE books SET title = ?, author = ?, yearPublished = ? WHERE isbn = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
             PreparedStatement pstmt = conn.prepareStatement(updateQuery)) {

            // Проверка дали книгата съществува
            checkStmt.setString(1, updatedBook.getIsbn());
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            if (rs.getInt(1) == 0) {
                throw new Unexistent(); // Хвърля грешка, ако книгата не съществува
            }

            // Актуализиране на книгата
            pstmt.setString(1, updatedBook.getTitle());
            pstmt.setString(2, updatedBook.getAuthor());
            pstmt.setInt(3, updatedBook.getYearPublished());
            pstmt.setString(4, updatedBook.getIsbn());
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Book updated successfully.");
            } else {
                System.out.println("No book updated. ISBN might be incorrect.");
            }
        } catch (SQLException | Unexistent e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }

}




