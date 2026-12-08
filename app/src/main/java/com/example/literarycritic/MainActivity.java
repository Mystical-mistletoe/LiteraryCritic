package com.example.literarycritic;

import android.os.Bundle;

import android.widget.ListView;


import androidx.appcompat.app.AppCompatActivity;


/**
 * Главный экран - список книг. Пользователь может открыть книгу,
 * добавить новую или выйти из аккаунта.
 */
public class MainActivity extends AppCompatActivity {

    private ListView bookList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bookList = findViewById(R.id.bookList);

    }
}