package controller;

import model.Book;
import util.FileHandler;

import java.util.ArrayList;

public class BookController {
    private ArrayList<Book> books;

    public BookController() {
        this.books = FileHandler.readBooksFromFile("books.dat");
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
        FileHandler.writeBooksToFile(books, "books.dat");
    }

    public ArrayList<Book> searchBooks(String genre, String title, String author) {
        ArrayList<Book> searchResults = new ArrayList<>();
        for (Book book : books) {
            if ((genre == null || book.getGenre().equalsIgnoreCase(genre)) &&
                (title == null || book.getTitle().toLowerCase().contains(title.toLowerCase())) &&
                (author == null || book.getAuthor().toLowerCase().contains(author.toLowerCase()))) {
                searchResults.add(book);
            }
        }
        return searchResults;
    }
}
