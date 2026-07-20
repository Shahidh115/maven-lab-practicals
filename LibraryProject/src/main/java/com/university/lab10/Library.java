package com.university.lab10;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service class managing a collection of Book objects (Composition principle).
 * 
 * @author Student
 * @version 1.0.0
 */
public class Library {

    private String libraryName;
    private List<Book> books;

    /**
     * Constructor initializing library with name and empty catalog.
     * 
     * @param libraryName Name of the library instance
     */
    public Library(String libraryName) {
        this.libraryName = libraryName;
        this.books = new ArrayList<>();
    }

    /**
     * Add a book to the library catalog.
     * 
     * @param book Book entity
     */
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added: " + book.getTitle());
    }

    /**
     * Search book by title substring (case-insensitive).
     * 
     * @param title Title search key
     * @return Optional containing matched Book if present
     */
    public Optional<Book> findBookByTitle(String title) {
        return books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    /**
     * Displays all books in library.
     */
    public void displayCatalog() {
        System.out.println("\n=== Catalog for: " + libraryName + " ===");
        if (books.isEmpty()) {
            System.out.println("No books currently in library.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
