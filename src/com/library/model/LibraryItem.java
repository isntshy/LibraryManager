package com.library.model;

import java.time.Year;
import java.util.UUID;

public abstract class LibraryItem implements Borrowable {
    private final UUID id = UUID.randomUUID();
    private String title;
    private int year;
    private String borrower;

    protected LibraryItem(String title, int year) {
        setTitle(title);
        setYear(year);
    }

    protected static String required(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " is required.");
        }
        return value.strip();
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getBorrower() { return borrower; }

    public final void setTitle(String title) { this.title = required(title, "Title"); }

    public final void setYear(int year) {
        int current = Year.now().getValue();
        if (year < 1450 || year > current) {
            throw new IllegalArgumentException("Year must be between 1450 and " + current + ".");
        }
        this.year = year;
    }

    @Override public boolean isBorrowed() { return borrower != null; }

    @Override public void borrow(String name) {
        if (isBorrowed()) throw new IllegalStateException("This item is already borrowed.");
        borrower = required(name, "Borrower's name");
    }

    @Override public void returnItem() {
        if (!isBorrowed()) throw new IllegalStateException("This item is already available.");
        borrower = null;
    }

    public String getStatus() { return isBorrowed() ? "Borrowed" : "Available"; }
    public abstract String getDetails();

    @Override public String toString() { return title + " (" + year + ")"; }
}
