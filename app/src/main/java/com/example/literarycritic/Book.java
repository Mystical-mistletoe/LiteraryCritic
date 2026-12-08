package com.example.literarycritic;

/**
 * класс книг
 * хранит поля одной книги
 */
public class Book {
    public static int STATUS_PLANNED = 0;
    public static int STATUS_READING = 1;
    public static int STATUS_READ = 2;
    private long id;
    private String title = "";
    private String author = "";
    private String genre = "";
    private int year;
    private int pages;
    private int status = STATUS_PLANNED;
    private String description = "";
    private long createdAt;
    // не хранятся в таблице, нужны для статистики
    private float averageRating;
    private int reviewCount;

    public Book() {

    }
    public Book(String title, String author) {
        this.title = title == null ? "" : title;
        this.author = author == null ? "" : author;
        this.createdAt = System.currentTimeMillis();
    }

}
