package com.example.literarycritic;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class BookEditActivity extends AppCompatActivity {

    private static final String EXTRA_BOOK_ID = "edit_book_id";

    public static Intent createIntent(Context context, long bookId) {
        Intent intent = new Intent(context, BookEditActivity.class);
        intent.putExtra(EXTRA_BOOK_ID, bookId);
        return intent;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_book_edit);


        DatabaseHelper db = new DatabaseHelper(this);
        EditText title = findViewById(R.id.titleInput);
        EditText author = findViewById(R.id.authorInput);
        EditText genre = findViewById(R.id.genreInput);
        EditText year = findViewById(R.id.yearInput);
        EditText pages = findViewById(R.id.pagesInput);
        EditText description = findViewById(R.id.descriptionInput);
        Spinner status = findViewById(R.id.statusSpinner);
        status.setAdapter(ArrayAdapter.createFromResource(
                this, R.array.status_array,
                android.R.layout.simple_spinner_item));

        findViewById(R.id.saveBookButton).setOnClickListener(v ->
        {
            Book book = new Book();
            book.setTitle(title.getText().toString().trim());
            book.setAuthor(author.getText().toString().trim());
            book.setGenre(genre.getText().toString().trim());
            book.setYear(parse(year.getText().toString()));
            book.setPages(parse(pages.getText().toString()));
            book.setDescription(description.getText().toString().trim());
            book.setStatus(status.getSelectedItemPosition());
            if (book.getTitle().isEmpty() || book.getAuthor().isEmpty()) {
                Toast.makeText(this, "Нужны название и автор",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            db.addBook(book);
            finish();
        });
    }

    private int parse(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return 0;
        }
    }
}