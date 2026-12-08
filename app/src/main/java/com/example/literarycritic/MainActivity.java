package com.example.literarycritic;

import android.content.Intent;
import android.os.Bundle;
import com.example.literarycritic.Session;

import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

/**
 * Главный экран - список книг. Пользователь может открыть книгу,
 * добавить новую или выйти из аккаунта.
 */
public class MainActivity extends AppCompatActivity {

    private ListView bookList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }
}