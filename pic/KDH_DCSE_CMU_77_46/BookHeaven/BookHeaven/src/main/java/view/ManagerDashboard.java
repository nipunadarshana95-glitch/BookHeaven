package view;

import controller.BookController;
import controller.UserController;
import model.Book;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ManagerDashboard extends JFrame {

    private BookController bookController;
    private UserController userController;
    private JTable bookTable;
    private DefaultTableModel tableModel;

    private javax.swing.JButton jButtonAddNewBook;
    private javax.swing.JButton jButtonCreateCashierAccounts;
    private javax.swing.JButton jButtonLogout;
    private javax.swing.JButton jButtonManageUsers;
    private javax.swing.JButton jButtonSearchBooks;
    private javax.swing.JButton jButtonViewBookList;
    private javax.swing.JLabel jLabelTitle;

    public ManagerDashboard() {
        bookController = new BookController();
        userController = new UserController();
        initComponents();
        displayBookList();
    }

    private void initComponents() {
        jLabelTitle = new javax.swing.JLabel();
        jButtonViewBookList = new javax.swing.JButton();
        jButtonAddNewBook = new javax.swing.JButton();
        jButtonSearchBooks = new javax.swing.JButton();
        jButtonManageUsers = new javax.swing.JButton();
        jButtonCreateCashierAccounts = new javax.swing.JButton();
        jButtonLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        jLabelTitle.setFont(new java.awt.Font("Tahoma", 1, 18));
        jLabelTitle.setText("Manager Dashboard");

        jButtonViewBookList.setText("View Book List");
        jButtonViewBookList.addActionListener(e -> displayBookList());

        jButtonAddNewBook.setText("Add New Book");
        jButtonAddNewBook.addActionListener(e -> showAddBookDialog());

        jButtonSearchBooks.setText("Search Books");
        jButtonSearchBooks.addActionListener(e -> showSearchDialog());

        jButtonManageUsers.setText("Manage Users");
        jButtonManageUsers.addActionListener(e -> showManageUsersDialog());

        jButtonCreateCashierAccounts.setText("Create Cashier Accounts");
        jButtonCreateCashierAccounts.addActionListener(e -> showCreateCashierAccountDialog());

        jButtonLogout.setText("Logout");
        jButtonLogout.addActionListener(e -> logout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(6, 1, 5, 5));
        buttonPanel.add(jButtonViewBookList);
        buttonPanel.add(jButtonAddNewBook);
        buttonPanel.add(jButtonSearchBooks);
        buttonPanel.add(jButtonManageUsers);
        buttonPanel.add(jButtonCreateCashierAccounts);
        buttonPanel.add(jButtonLogout);

        String[] columnNames = {"Title", "Author", "Genre", "Price"};
        tableModel = new DefaultTableModel(columnNames, 0);
        bookTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(bookTable);

        add(jLabelTitle, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        pack();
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
                displayBookList();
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

    private void showManageUsersDialog() {
        JDialog manageUsersDialog = new JDialog(this, "Manage Users", true);
        manageUsersDialog.setSize(600, 400);

        String[] columnNames = {"Username", "Role"};
        DefaultTableModel userTableModel = new DefaultTableModel(columnNames, 0);
        JTable userTable = new JTable(userTableModel);

        ArrayList<User> users = userController.getUsers();
        for (User user : users) {
            Object[] row = {user.getUsername(), user.getRole()};
            userTableModel.addRow(row);
        }

        JScrollPane scrollPane = new JScrollPane(userTable);
        manageUsersDialog.add(scrollPane);
        manageUsersDialog.setVisible(true);
    }

    private void showCreateCashierAccountDialog() {
        JDialog createCashierDialog = new JDialog(this, "Create Cashier Account", true);
        createCashierDialog.setSize(400, 250);
        createCashierDialog.setLayout(new GridLayout(4, 2));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        createCashierDialog.add(new JLabel("Username:"));
        createCashierDialog.add(usernameField);
        createCashierDialog.add(new JLabel("Password:"));
        createCashierDialog.add(passwordField);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            User newUser = new User(username, password, "Cashier");
            userController.addUser(newUser);
            createCashierDialog.dispose();
        });

        createCashierDialog.add(saveButton);
        createCashierDialog.setVisible(true);
    }

    private void logout() {
        this.dispose();
        new LoginScreen().setVisible(true);
    }
}
