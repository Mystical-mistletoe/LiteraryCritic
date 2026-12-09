package com.example.literarycritic;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;


import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;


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

        // Стрелка «назад» в ActionBar.
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        writeReviewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(ReviewEditActivity.createIntent(BookDetailActivity.this, bookId));
            }
        });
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
        reviewsContainer.removeAllViews();
        List<Review> reviews = db.getReviews(bookId);
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Review review : reviews) {
            View view = inflater.inflate(R.layout.item_review, reviewsContainer, false);

            TextView author = view.findViewById(R.id.reviewAuthor);
            TextView rating = view.findViewById(R.id.reviewRating);
            TextView summary = view.findViewById(R.id.reviewSummary);
            TextView text = view.findViewById(R.id.reviewText);
            TextView quote = view.findViewById(R.id.reviewQuote);
            TextView date = view.findViewById(R.id.reviewDate);

            author.setText(getString(R.string.review_by, review.getUsername()));
            rating.setText(review.getRatingText());

            summary.setText(review.getSummary());
            summary.setVisibility(TextUtils.isEmpty(review.getSummary())
                    ? View.GONE : View.VISIBLE);

            text.setText(review.getReviewText());
            text.setVisibility(TextUtils.isEmpty(review.getReviewText())
                    ? View.GONE : View.VISIBLE);

            if (TextUtils.isEmpty(review.getQuote())) {
                quote.setVisibility(View.GONE);
            } else {
                quote.setVisibility(View.VISIBLE);
                quote.setText("«" + review.getQuote() + "»");
            }

            date.setText(review.getDateText());
            reviewsContainer.addView(view);
        }

        noReviewsText.setVisibility(reviews.isEmpty() ? View.VISIBLE : View.GONE);
    }
    private void updateReviewButton()
    {
        Review myReview = db.getReview(bookId, Session.getUserId(this));
        writeReviewButton.setText(myReview == null
                ? R.string.write_review
                : R.string.edit_my_review);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_book_detail, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            finish();
            return true;
        }
        if (id == R.id.actionEdit) {
            startActivity(BookEditActivity.createIntent(this, bookId));
            return true;
        }
        if (id == R.id.actionDelete) {
            confirmDelete();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    /** Перед удалением всегда спрашиваем подтверждение. */
    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_book_title)
                .setMessage(getString(R.string.delete_book_message, book.getTitle()))
                .setPositiveButton(R.string.delete, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        db.deleteBook(bookId);
                        finish();
                    }
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

}