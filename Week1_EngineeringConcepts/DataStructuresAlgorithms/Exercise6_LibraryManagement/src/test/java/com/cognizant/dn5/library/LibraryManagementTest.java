package com.cognizant.dn5.library;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryManagementTest {

    private LibraryManagement library;
    private Book b1;
    private Book b2;

    @BeforeEach
    public void setUp() {
        library = new LibraryManagement();
        b1 = new Book("B001", "1984", "George Orwell");
        b2 = new Book("B002", "To Kill a Mockingbird", "Harper Lee");
    }

    @Test
    public void testAddBook() {
        assertTrue(library.addBook(b1));
        assertFalse(library.addBook(b1)); // Should not add duplicate
        assertEquals(1, library.getAvailableBooksCount());
    }

    @Test
    public void testProcessRequest() {
        library.addBook(b1);
        library.addBook(b2);

        library.requestBook(b1);
        library.requestBook(b2);

        Book fulfilled1 = library.processNextRequest();
        assertNotNull(fulfilled1);
        assertEquals("B001", fulfilled1.getBookId());
        assertEquals(1, library.getAvailableBooksCount());

        Book fulfilled2 = library.processNextRequest();
        assertNotNull(fulfilled2);
        assertEquals("B002", fulfilled2.getBookId());
        assertEquals(0, library.getAvailableBooksCount());

        assertNull(library.processNextRequest());
    }

    @Test
    public void testProcessRequestForUnavailableBook() {
        library.addBook(b1);
        library.requestBook(b2); // Requesting b2 which is not in library

        Book fulfilled = library.processNextRequest();
        assertNull(fulfilled);
        assertEquals(1, library.getAvailableBooksCount());
    }
}
