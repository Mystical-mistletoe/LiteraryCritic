package com.example.literarycritic;

import static java.lang.Integer.parseInt;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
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


    private DatabaseHelper db;
    private long bookId;
    private Book existingBook;

    private EditText titleInput;
    private EditText authorInput;
    private EditText genreInput;
    private EditText yearInput;
    private EditText pagesInput;
    private EditText descriptionInput;
    private Spinner statusSpinner;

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


        bookId = getIntent().getLongExtra(EXTRA_BOOK_ID, -1L);
        db = new DatabaseHelper(this);

        titleInput = findViewById(R.id.titleInput);
        authorInput = findViewById(R.id.authorInput);
        genreInput = findViewById(R.id.genreInput);
        yearInput = findViewById(R.id.yearInput);
        pagesInput = findViewById(R.id.pagesInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        statusSpinner = findViewById(R.id.statusSpinner);
        Button saveButton = findViewById(R.id.saveBookButton);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(bookId > 0
                    ? R.string.edit_book_title
                    : R.string.add_book_title);
        }
        // Простой выпадающий список: В планах / Читаю / Прочитано
        ArrayAdapter<CharSequence> statusAdapter = ArrayAdapter.createFromResource(
                this, R.array.status_array, android.R.layout.simple_spinner_item);
        statusAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        statusSpinner.setAdapter(statusAdapter);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveBook();
            }
        });

        if (bookId > 0) {
            existingBook = db.getBook(bookId);
            if (existingBook == null) {
                finish();
                return;
            }
            fillFields(existingBook);
        }
    }

    // Переносит данные книги в поля формы
    private void fillFields(Book book) {
        titleInput.setText(book.getTitle());
        authorInput.setText(book.getAuthor());
        genreInput.setText(book.getGenre());
        yearInput.setText(book.getYear() > 0 ? String.valueOf(book.getYear()) : "");
        pagesInput.setText(book.getPages() > 0 ? String.valueOf(book.getPages()) : "");
        descriptionInput.setText(book.getDescription());
        statusSpinner.setSelection(book.getStatus());
    }
    private void saveBook() {
        String title = text(titleInput);
        String author = text(authorInput);

        // Сбрасываем старые сообщения об ошибках.
        titleInput.setError(null);
        authorInput.setError(null);

        if (title.isEmpty()) {
            titleInput.setError(getString(R.string.error_title_required));
            titleInput.requestFocus();
            return;
        }
        if (author.isEmpty()) {
            authorInput.setError(getString(R.string.error_author_required));
            authorInput.requestFocus();
            return;
        }

        Book book = existingBook != null ? existingBook : new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(text(genreInput));
        book.setYear(parseInt(text(yearInput)));
        book.setPages(parseInt(text(pagesInput)));
        book.setDescription(text(descriptionInput));
        book.setStatus(statusSpinner.getSelectedItemPosition());

        if (existingBook != null) {
            db.updateBook(book);
            Toast.makeText(this, R.string.book_updated, Toast.LENGTH_SHORT).show();
        } else {
            db.addBook(book);
            Toast.makeText(this, R.string.book_added, Toast.LENGTH_SHORT).show();
        }

        finish();
    }
    private String text(EditText input) {
        return input.getText().toString().trim();
    }

    private int parse(String s) {
        try {
            return parseInt(s.trim());
        } catch (Exception e) {
            return 0;
        }
    }
}