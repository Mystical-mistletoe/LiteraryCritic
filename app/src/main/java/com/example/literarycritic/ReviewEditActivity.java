package com.example.literarycritic;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class ReviewEditActivity extends AppCompatActivity {

    private static final String EXTRA_BOOK_ID = "review_book_id";

    private DatabaseHelper db;
    private long bookId;
    private long userId;
    private Review existingReview;

    private RatingBar ratingBar;
    private TextView ratingLabel;
    private EditText summaryInput;
    private EditText reviewInput;
    private EditText quoteInput;
    private Button deleteButton;

    public static Intent createIntent(Context context, long bookId) {
        Intent intent = new Intent(context, ReviewEditActivity.class);
        intent.putExtra(EXTRA_BOOK_ID, bookId);
        return intent;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review_edit);

        bookId = getIntent().getLongExtra(EXTRA_BOOK_ID, -1L);
        userId = Session.getUserId(this);
        db = new DatabaseHelper(this);

        Book book = db.getBook(bookId);
        if (book == null || userId <= 0) {
            finish();
            return;
        }

        // Ищем именно свою рецензию, чтобы случайно не изменить чужую.
        existingReview = db.getReview(bookId, userId);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.review_edit_title);
        }

        TextView bookTitle = findViewById(R.id.reviewBookTitle);
        TextView bookAuthor = findViewById(R.id.reviewBookAuthor);
        bookTitle.setText(book.getTitle());
        bookAuthor.setText(book.getAuthor());

        ratingBar = findViewById(R.id.reviewRatingBar);
        ratingLabel = findViewById(R.id.reviewRatingLabel);
        summaryInput = findViewById(R.id.summaryInput);
        reviewInput = findViewById(R.id.reviewInput);
        quoteInput = findViewById(R.id.quoteInput);
        deleteButton = findViewById(R.id.deleteReviewButton);
        Button saveButton = findViewById(R.id.saveReviewButton);

        // При движении звёзд обновляем подпись «Ваша оценка: 4».
        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar bar, float rating, boolean fromUser) {
                updateRatingLabel(rating);
            }
        });

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveReview();
            }
        });

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmDelete();
            }
        });

        if (existingReview != null) {
            // Рецензия уже есть - заполняем поля ее данными.
            ratingBar.setRating(existingReview.getRating());
            summaryInput.setText(existingReview.getSummary());
            reviewInput.setText(existingReview.getReviewText());
            quoteInput.setText(existingReview.getQuote());
            updateRatingLabel(existingReview.getRating());
            deleteButton.setVisibility(View.VISIBLE);
        } else {
            updateRatingLabel(0);
            deleteButton.setVisibility(View.GONE);
        }
    }

    // Подпись под звездами
    private void updateRatingLabel(float rating) {
        if (rating <= 0) {
            ratingLabel.setText(R.string.rating_not_set);
        } else {
            ratingLabel.setText(String.format(Locale.getDefault(),
                    getString(R.string.rating_value), rating));
        }
    }

    // Проверяет оценку и текст, затем сохраняет рецензию
    private void saveReview() {
        int rating = (int) ratingBar.getRating();
        String summary = text(summaryInput);
        String reviewText = text(reviewInput);
        String quote = text(quoteInput);

        summaryInput.setError(null);
        reviewInput.setError(null);

        if (rating < 1) {
            Toast.makeText(this, R.string.error_rating_required, Toast.LENGTH_SHORT).show();
            return;
        }
        if (summary.isEmpty() && reviewText.isEmpty()) {
            String error = getString(R.string.error_text_required);
            summaryInput.setError(error);
            reviewInput.setError(error);
            summaryInput.requestFocus();
            return;
        }

        // Если рецензия уже была - обновляем , иначе создаем новую
        Review review = existingReview != null ? existingReview : new Review();
        review.setBookId(bookId);
        review.setUserId(userId);
        review.setRating(rating);
        review.setSummary(summary);
        review.setReviewText(reviewText);
        review.setQuote(quote);

        db.saveReview(review);

        Toast.makeText(this, R.string.review_saved, Toast.LENGTH_SHORT).show();
        finish();
    }

    // Удаление своей рецензии с подтверждением
    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_review_title)
                .setMessage(R.string.delete_review_message)
                .setPositiveButton(R.string.delete, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        db.deleteReview(bookId, userId);
                        Toast.makeText(ReviewEditActivity.this,
                                R.string.review_deleted, Toast.LENGTH_SHORT).show();
                        finish();
                    }
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private String text(EditText input) {
        return input.getText().toString().trim();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}