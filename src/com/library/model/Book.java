package com.library.model;

public final class Book extends LibraryItem {
    private String author;
    private String genre;

    public Book(String title, String author, int year, String genre) {
        super(title, year);
        setAuthor(author);
        setGenre(genre);
    }

    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public void setAuthor(String author) { this.author = required(author, "Author"); }
    public void setGenre(String genre) { this.genre = required(genre, "Genre"); }

    @Override public String getDetails() {
        return toString() + "\nAuthor: " + author + "\nGenre: " + genre;
    }
}
