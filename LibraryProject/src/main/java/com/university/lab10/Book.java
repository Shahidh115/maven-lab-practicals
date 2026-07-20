package com.university.lab10;

/**
 * Domain entity representing a Book.
 * 
 * @author Student
 * @version 1.0.0
 */
public class Book {

    private String isbn;
    private String title;
    private String author;
    private double price;

    /**
     * Parameterized constructor.
     * 
     * @param isbn International Standard Book Number
     * @param title Book Title
     * @param author Author Name
     * @param price Price of the book
     */
    public Book(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("Book [ISBN: %s | Title: %-25s | Author: %-15s | Price: $%.2f]",
                isbn, title, author, price);
    }
}
