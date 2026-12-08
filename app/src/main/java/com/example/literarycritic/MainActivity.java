package com.example.literarycritic;

import android.content.Intent;
import android.os.Bundle;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;


/**
 * Главный экран - список книг. Пользователь может открыть книгу,
 * добавить новую или выйти из аккаунта.
 */
public class MainActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private BookAdapter adapter;
    private ListView bookList;
    private TextView emptyView;
    private List<Book> allBooks = new ArrayList<>();
    private List<Book> books = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        if (!Session.isLoggedIn(this)) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        bookList = findViewById(R.id.bookList);
        emptyView = findViewById(R.id.emptyView);

        ImageButton addButton = findViewById(R.id.addBookButton);

        adapter = new BookAdapter(this);
        bookList.setAdapter(adapter);

    }

    private void loadBooks() {
        allBooks = db.getBooks();
        showBooks();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBooks();
    }

    private void showBooks() {
        List<Book> result = new ArrayList<>();

        for (Book book : allBooks) {
                result.add(book);
        }
        adapter.setBooks(result);
        emptyView.setVisibility(View.GONE);
    }



}