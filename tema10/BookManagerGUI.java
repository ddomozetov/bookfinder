package tema10; // пакет

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.List;

public class BookManagerGUI {
    private JFrame frame;
    private JTextArea displayArea;
    private JTextField isbnField, titleField, authorField, yearField, searchField;
    private JButton addButton, searchTitleButton, searchAuthorButton, removeButton, printButton, editButton;
    private BookRepository bookRepository;

    public BookManagerGUI() { // конструктор
        chooseRepositoryType(); // Избиране на типа на репозитория (в паметта или база данни)

        frame = new JFrame("My Books"); // Създаване на прозорец
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout()); // използваме подредба BorderLayout

        displayArea = new JTextArea(); // Област за показване на книгите
        displayArea.setEditable(false);
        displayArea.setLineWrap(true);
        displayArea.setWrapStyleWord(true);// да редят думите на нови редове при нужда
        frame.add(new JScrollPane(displayArea), BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new GridLayout(5, 1, 5, 5)); // Панел за въвеждане на нови книги
        inputPanel.add(new JLabel("ISBN:"));
        isbnField = new JTextField();
        inputPanel.add(isbnField);
        inputPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);
        inputPanel.add(new JLabel("Author:"));
        authorField = new JTextField();
        inputPanel.add(authorField);
        inputPanel.add(new JLabel("Year:"));
        yearField = new JTextField();
        inputPanel.add(yearField);
        addButton = new JButton("Add Book"); // Бутон за добавяне на книга
        inputPanel.add(addButton);
        frame.add(inputPanel, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(); // Панел за търсене на книги
        searchField = new JTextField(15);
        searchTitleButton = new JButton("Search by Title"); // Бутон за търсене по заглавие
        searchAuthorButton = new JButton("Search by Author"); // Бутон за търсене по автор
        searchPanel.add(searchField);
        searchPanel.add(searchTitleButton);
        searchPanel.add(searchAuthorButton);
        frame.add(searchPanel, BorderLayout.SOUTH);

        JPanel buttonPanel = new JPanel(); // Панел за бутони за управление
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS)); // зада са един над друг
        printButton = new JButton("Print All Books"); // Бутон за принтиране на всички книги
        removeButton = new JButton("Remove by isbn"); // Бутон за премахване на книга
        editButton = new JButton("Edit by isbn"); // Бутон за редактиране на книга

        buttonPanel.add(addButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(searchTitleButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(searchAuthorButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(removeButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(editButton); // Добавяне на бутона за редактиране
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(printButton);
        frame.add(buttonPanel, BorderLayout.EAST);

        addListeners(); // Добавяне на слушатели за събития
        frame.setVisible(true); // Показване на прозореца
    }

    private void chooseRepositoryType() {
        String[] options = {"In-Memory Repository", "Database Repository"}; // Опции за избор на тип репозитория
        int choice = JOptionPane.showOptionDialog(
                null, "Choose type:", "Repository Selection",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, options, options[0]
        );
        if (choice == 1) {
            bookRepository = new DatabaseBookRepository();  // Избор на репозитория за база данни
            JOptionPane.showMessageDialog(null, "Using Database Repository");  // Показване на съобщение за база данни
        } else {
            bookRepository = new InMemoryBookRepository();  // Избор на репозитория за памет
            JOptionPane.showMessageDialog(null, "Using In-Memory Repository");  // Показване на съобщение за памет
        }

    }

    private void addListeners() {
        // Слушател за добавяне на нова книга
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String isbn = isbnField.getText();
                String title = titleField.getText();
                String author = authorField.getText();
                int year = Integer.parseInt(yearField.getText());
                bookRepository.addBook(new Book(isbn, title, author, year)); // Добавяне на книга в репозитория
                displayArea.append("Book added: " + title + "\n"); // Показване на съобщение
            }
        });

        // Слушател за търсене на книга по заглавие
        searchTitleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String title = searchField.getText();
                List<Book> books = bookRepository.findBookByTitle(title); // Търсене на книги по заглавие
                displayBooks(books); // Показване на намерените книги
            }
        });

        // Слушател за търсене на книга по автор
        searchAuthorButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String author = searchField.getText();
                List<Book> books = bookRepository.findBookByAuthor(author); // Търсене на книги по автор
                displayBooks(books); // Показване на намерените книги
            }
        });

        // Слушател за премахване на книга
        removeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String isbn = searchField.getText();
                bookRepository.removeBook(isbn); // Премахване на книга по ISBN
                displayArea.append("Book removed with ISBN: " + isbn + "\n"); // Показване на съобщение
            }
        });

        // Слушател за принтиране на всички книги
        printButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayBooks(bookRepository.getBooks()); // Показване на всички книги
            }
        });

        // Слушател за редактиране на книга
        editButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String isbn = searchField.getText();
                Book bookToEdit = bookRepository.findBookByIsbn(isbn); // Търсене на книгата по ISBN

                // Ако книгата е намерена, показваме прозорец за редактиране
                if (bookToEdit != null) {
                    JTextField newTitleField = new JTextField(bookToEdit.getTitle());
                    JTextField newAuthorField = new JTextField(bookToEdit.getAuthor());
                    JTextField newYearField = new JTextField(String.valueOf(bookToEdit.getYearPublished()));

                    // Създаване на прозорец с полета за новите данни
                    Object[] fields = {
                            "New Title:", newTitleField,
                            "New Author:", newAuthorField,
                            "New Year:", newYearField
                    };

                    // Потвърждение за редактиране
                    int option = JOptionPane.showConfirmDialog(null, fields, "Edit Book", JOptionPane.OK_CANCEL_OPTION);
                    if (option == JOptionPane.OK_OPTION) {
                        // Промяна на стойностите на книгата
                        bookToEdit.setTitle(newTitleField.getText());
                        bookToEdit.setAuthor(newAuthorField.getText());
                        bookToEdit.setYearPublished(Integer.parseInt(newYearField.getText()));

                        bookRepository.updateBook(bookToEdit);  // Обновяваме базата данни

                        displayArea.append("Book updated: " + bookToEdit.getTitle() + "\n"); // Показване на съобщение
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Book with ISBN " + isbn + " not found!"); // Ако не се намери книга
                }
            }
        });
    }

    // Метод за показване на списък с книги
    private void displayBooks(List<Book> books) {
        displayArea.setText("");
        for (Book book : books) {
            displayArea.append(book.getIsbn() + " - " + book.getTitle() + " by " + book.getAuthor() + "\n");
        }
    }

    // Основен метод за стартиране на програмата
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new BookManagerGUI(); // Създаване на GUI за управление на книги
            }
        });
    }
}
