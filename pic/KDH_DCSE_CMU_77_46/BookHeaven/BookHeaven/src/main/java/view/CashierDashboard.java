package view;

import controller.BookController;
import model.Book;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class CashierDashboard extends JFrame {

    private BookController bookController;
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JButton jButtonViewBookList;
    private JButton jButtonAddNewBook;
    private JButton jButtonSearchBooks;
    private JButton jButtonLogout;

    public CashierDashboard() {
        bookController = new BookController();
        initComponents();
        displayBookList();
    }

    private void initComponents() {
        setTitle("Cashier Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Initialize buttons
        jButtonViewBookList = new JButton("View Book List");
        jButtonAddNewBook = new JButton("Add New Book");
        jButtonSearchBooks = new JButton("Search Books");
        jButtonLogout = new JButton("Logout");

        // Add action listeners to buttons
        jButtonViewBookList.addActionListener(e -> displayBookList());
        jButtonAddNewBook.addActionListener(e -> showAddBookDialog());
        jButtonSearchBooks.addActionListener(e -> showSearchDialog());
        jButtonLogout.addActionListener(e -> logout());

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(jButtonViewBookList);
        buttonPanel.add(jButtonAddNewBook);
        buttonPanel.add(jButtonSearchBooks);
        buttonPanel.add(jButtonLogout);

        // Table setup
        String[] columnNames = {"Title", "Author", "Genre", "Price"};
        tableModel = new DefaultTableModel(columnNames, 0);
        bookTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(bookTable);

        // Add components to the frame
        add(buttonPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void displayBookList() {
        ArrayList<Book> books = bookController.getBooks();
        tableModel.setRowCount(0); // Clear the table

        for (Book book : books) {
            Object[] row = {book.getTitle(), book.getAuthor(), book.getGenre(), book.getPrice()};
            tableModel.addRow(row);
        }
    }

    private void showAddBookDialog() {
        JDialog addBookDialog = new JDialog(this, "Add New Book", true);
        addBookDialog.setSize(400, 300);
        addBookDialog.setLayout(new GridLayout(5, 2));

        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField genreField = new JTextField();
        JTextField priceField = new JTextField();

        addBookDialog.add(new JLabel("Title:"));
        addBookDialog.add(titleField);
        addBookDialog.add(new JLabel("Author:"));
        addBookDialog.add(authorField);
        addBookDialog.add(new JLabel("Genre:"));
        addBookDialog.add(genreField);
        addBookDialog.add(new JLabel("Price:"));
        addBookDialog.add(priceField);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            try {
                String title = titleField.getText();
                String author = authorField.getText();
                String genre = genreField.getText();
                double price = Double.parseDouble(priceField.getText());

                Book newBook = new Book(title, author, genre, price);
                bookController.addBook(newBook);
                displayBookList(); // Refresh the book list
                addBookDialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(addBookDialog, "Please enter a valid price.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        addBookDialog.add(saveButton);
        addBookDialog.setVisible(true);
    }

    private void showSearchDialog() {
        JDialog searchDialog = new JDialog(this, "Search Books", true);
        searchDialog.setSize(400, 200);
        searchDialog.setLayout(new GridLayout(4, 2));

        JTextField genreField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();

        searchDialog.add(new JLabel("Genre:"));
        searchDialog.add(genreField);
        searchDialog.add(new JLabel("Title:"));
        searchDialog.add(titleField);
        searchDialog.add(new JLabel("Author:"));
        searchDialog.add(authorField);

        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> {
            String genre = genreField.getText().isEmpty() ? null : genreField.getText();
            String title = titleField.getText().isEmpty() ? null : titleField.getText();
            String author = authorField.getText().isEmpty() ? null : authorField.getText();

            ArrayList<Book> searchResults = bookController.searchBooks(genre, title, author);
            displaySearchResults(searchResults);
            searchDialog.dispose();
        });

        searchDialog.add(searchButton);
        searchDialog.setVisible(true);
    }

    private void displaySearchResults(ArrayList<Book> books) {
        tableModel.setRowCount(0); // Clear the table

        for (Book book : books) {
            Object[] row = {book.getTitle(), book.getAuthor(), book.getGenre(), book.getPrice()};
            tableModel.addRow(row);
        }
    }

    private void logout() {
        // Implement logout functionality
        this.dispose();
        new LoginScreen().setVisible(true);
    }
}
