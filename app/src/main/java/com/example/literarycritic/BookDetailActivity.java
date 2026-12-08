package com.example.literarycritic;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;


public class BookDetailActivity extends AppCompatActivity {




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
    private void loadbook()
    {

    }
    private void showReviews()
    {

    }
    private void updateReviewButton()
    {

    }

}