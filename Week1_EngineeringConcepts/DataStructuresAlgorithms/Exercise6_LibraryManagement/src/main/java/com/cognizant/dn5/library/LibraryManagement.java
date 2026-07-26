package com.cognizant.dn5.library;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class LibraryManagement {
    private Set<Book> availableBooks;
    private Queue<Book> bookRequests;

    public LibraryManagement() {
        this.availableBooks = new HashSet<>();
        this.bookRequests = new LinkedList<>();
    }

    public boolean addBook(Book book) {
        // Set will return false if book already exists
        return availableBooks.add(book);
    }

    public boolean isBookAvailable(Book book) {
        return availableBooks.contains(book);
    }

    public void requestBook(Book book) {
        bookRequests.offer(book);
    }

    public Book processNextRequest() {
        Book requested = bookRequests.poll();
        if (requested != null && availableBooks.contains(requested)) {
            // Process the request by removing it from available books
            availableBooks.remove(requested);
            return requested;
        }
        return null; // Request couldn't be fulfilled or queue empty
    }

    public int getAvailableBooksCount() {
        return availableBooks.size();
    }
}
