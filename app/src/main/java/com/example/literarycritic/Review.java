package com.example.literarycritic;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Review {
    private long id;
    private long bookId;
    private long userId;
    private String username = "";
    private int rating;
    private String summary = "";
    private String reviewText = "";
    private String quote = "";
    private long createdAt;
    private long updatedAt;

    public Review() {
    }

    public Review(long bookId, long userId, int rating,
                  String summary, String reviewText, String quote) {
        this.bookId = bookId;
        this.userId = userId;
        this.rating = rating;
        this.summary = summary == null ? "" : summary;
        this.reviewText = reviewText == null ? "" : reviewText;
        this.quote = quote == null ? "" : quote;
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = this.createdAt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getBookId() {
        return bookId;
    }

    public void setBookId(long bookId) {
        this.bookId = bookId;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username == null ? "" : username;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary == null ? "" : summary;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText == null ? "" : reviewText;
    }

    public String getQuote() {
        return quote;
    }

    public void setQuote(String quote) {
        this.quote = quote == null ? "" : quote;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }

    //оценка в виде звездочек
    public String getRatingText() {
        return "★ " + rating;
    }

    //дата рецензии
    public String getDateText() {
        SimpleDateFormat format =
                new SimpleDateFormat("d MMMM yyyy", new Locale("ru"));
        return format.format(new Date(updatedAt));
    }
}
