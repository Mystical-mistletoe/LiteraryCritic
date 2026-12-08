package com.example.literarycritic;

import android.os.Bundle;

import android.widget.ListView;


import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;


/**
 * Главный экран - список книг. Пользователь может открыть книгу,
 * добавить новую или выйти из аккаунта.
 */
public class MainActivity extends AppCompatActivity {

    private ListView bookList;
    private BookAdapter adapter;
    //private List<Book> allBooks = new ArrayList<>();
    private List<Book> books = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bookList = findViewById(R.id.bookList);

        adapter = new BookAdapter(this);
        bookList.setAdapter(adapter);
        books.add(new Book("книга 2", "автор 2"));
        books.add(new Book("книга 3", "автор 3"));
        books.add(new Book("книга 1", "автор 1"));
        adapter.setBooks(books);

    }



}