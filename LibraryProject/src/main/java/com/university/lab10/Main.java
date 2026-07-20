package com.university.lab10;

import java.util.Optional;

/**
 * Task 10: Library Project
 * 
 * Demonstrates Object-Oriented Software Design principles using Maven.
 * 
 * @author Student
 * @version 1.0.0
 */
public class Main {

    /**
     * Entry point method.
     * 
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== University Library Management ===");

        Library library = new Library("Central University Campus Library");

        // Populate catalog using constructor object creation
        library.addBook(new Book("978-0134685991", "Effective Java", "Joshua Bloch", 45.99));
        library.addBook(new Book("978-0596009205", "Head First Design Patterns", "Eric Freeman", 39.50));
        library.addBook(new Book("978-0132350884", "Clean Code", "Robert C. Martin", 42.10));

        // Display full catalog
        library.displayCatalog();

        // Perform search lookup
        String searchTitle = "Clean Code";
        System.out.println("\nSearching for book title: '" + searchTitle + "'...");
        Optional<Book> foundBook = library.findBookByTitle(searchTitle);

        if (foundBook.isPresent()) {
            System.out.println("Book Found! -> " + foundBook.get());
        } else {
            System.out.println("Book not found in library catalog.");
        }
    }
}
