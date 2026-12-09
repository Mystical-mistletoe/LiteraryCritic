package com.example.literarycritic;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;


public class BookDetailActivity extends AppCompatActivity {


    public static final String EXTRA_BOOK_ID = "extra_book_id";
    private DatabaseHelper db;
    private long bookId;
    private Book book;

    private TextView titleText;
    private TextView authorText;
    private TextView metaText;
    private TextView statusText;
    private TextView averageText;
    private TextView descriptionText;
    private TextView noReviewsText;
    private LinearLayout reviewsContainer;
    private Button writeReviewButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        bookId = getIntent().getLongExtra(EXTRA_BOOK_ID, -1L);
        db = new DatabaseHelper(this);

        titleText = findViewById(R.id.detailTitle);
        authorText = findViewById(R.id.detailAuthor);
        metaText = findViewById(R.id.detailMeta);
        statusText = findViewById(R.id.detailStatus);
        averageText = findViewById(R.id.detailAverage);
        descriptionText = findViewById(R.id.detailDescription);
        noReviewsText = findViewById(R.id.noReviewsText);
        reviewsContainer = findViewById(R.id.reviewsContainer);
        writeReviewButton = findViewById(R.id.writeReviewButton);
    }
    @Override
    protected void onResume() {
        super.onResume();
        // После сохранения рецензии данные нужно перечитать.
        loadBook();
    }
    private void loadBook()
    {
        book = db.getBook(bookId);
        if (book == null) {
            finish();
            return;
        }

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(book.getTitle());
        }

        titleText.setText(book.getTitle());
        authorText.setText(book.getAuthor());
        metaText.setText(book.getMetaText());

        statusText.setText(book.getStatusText());

        // Средняя оценка по всем рецензиям.
        if (book.getReviewCount() > 0) {
            averageText.setText(getString(R.string.average_rating, book.getRatingText()));
        } else {
            averageText.setText(R.string.no_ratings_yet);
        }

        descriptionText.setText(TextUtils.isEmpty(book.getDescription())
                ? getString(R.string.detail_no_description)
                : book.getDescription());

        showReviews();
        updateReviewButton();
    }
    private void showReviews()
    {

    }
    private void updateReviewButton()
    {

    }

}