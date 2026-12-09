package com.example.literarycritic;

import java.util.Locale;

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

    public int getPages() {
        return pages;
    }
    public void setPages(int pages) {
        this.pages = pages;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author == null ? "" : author;
    }

    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre == null ? "" : genre;
    }

    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }

    public int getStatus() {
        return status;
    }
    public void setStatus(int status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description == null ? "" : description;
    }
    public long getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public float getAverageRating() {
        return averageRating;
    }
    public void setAverageRating(float averageRating) {
        this.averageRating = averageRating;
    }

    public int getReviewCount() {
        return reviewCount;
    }
    public void setReviewCount(int reviewCount) {
        this.reviewCount = reviewCount;
    }

    //текст статуса для карточки книга
    public String getStatusText() {
        if (status == STATUS_READING) {
            return "Читаю";
        }
        if (status == STATUS_READ) {
            return "Прочитано";
        }
        return "В планах";
    }

    public String getMetaText() {
        StringBuilder builder = new StringBuilder();
        if (year > 0) {
            builder.append(year);
        }
        if (genre != null && !genre.trim().isEmpty()) {
            if (builder.length() > 0) {
                builder.append(" * ");
            }
            builder.append(genre.trim());
        }
        if (pages > 0) {
            if (builder.length() > 0) {
                builder.append(" * ");
            }
            builder.append(pages).append(" стр.");
        }
        return builder.toString();
    }

    //Строка вида ★ 4,5. Если оценок нет - пустая строка
    public String getRatingText() {
        if (averageRating <= 0f) {
            return "";
        }
        return String.format(Locale.getDefault(), "★ %.1f", averageRating);
    }
}
