package tema10;//пакет

public class Book {
    private String title;//заглавие
    private String author;//автор
    private String isbn;//исбн
    private int yearPublished;//година на създаване

    public Book(String isbn, String title, String author, int yearPublished) {//конструктор за класа
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.yearPublished = yearPublished;
    }

    public String getTitle() {//връща заглавието
        return title;
    }

    public String getAuthor() {//връща автора
        return author;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setYearPublished(int yearPublished) {
        this.yearPublished = yearPublished;
    }

    public String getIsbn() {//връща isbn
        return isbn;
    }

    public int getYearPublished() {//връща годината
        return yearPublished;
    }
}
