package model;

public class Book {
    private int id;
    private String title;
    private String author;
    private String genre;
    private boolean availability;
    private String borrowerName;

    public Book(int id, String title, String author, String genre, boolean availability, String borrowerName) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.availability = availability;
        this.borrowerName = borrowerName;
    }

    public Book(String title, String author, String genre, boolean availability, String borrowerName) {
        this(0, title, author, genre, availability, borrowerName);
    }

    // Getters and setters omitted for brevity
}