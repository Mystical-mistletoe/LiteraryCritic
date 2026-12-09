package com.example.literarycritic;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;


import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


/**
 * Главный экран - список книг. Пользователь может открыть книгу,
 * добавить новую или выйти из аккаунта.
 */
public class MainActivity extends AppCompatActivity {

    private static final int SORT_TITLE = 0;
    private static final int SORT_YEAR = 1;
    private static final int SORT_NEW = 2;
    private DatabaseHelper db;
    private BookAdapter adapter;
    private TextView emptyView;


    private List<Book> allBooks = new ArrayList<>();
    private String searchQuery = "";
    private int sortMode = SORT_NEW; // 0 - новые, 1 - по названию, 2 - по автору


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
        ListView bookList = findViewById(R.id.bookList);
        emptyView = findViewById(R.id.emptyView);

        ImageButton addButton = findViewById(R.id.addBookButton);

        adapter = new BookAdapter(this);
        bookList.setAdapter(adapter);

        // Нажатие на строку списка открывает карточку книги.
        bookList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                openBook(adapter.getItem(position).getId());
            }
        });

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(BookEditActivity.createIntent(MainActivity.this, -1L));
            }
        });

    }

    private void openBook(long bookId) {
        Intent intent = new Intent(this, BookDetailActivity.class);
        intent.putExtra(BookDetailActivity.EXTRA_BOOK_ID, bookId);
        startActivity(intent);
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
            if (matchesSearch(book)) {
                result.add(book);
            }
        }
        Collections.sort(result, new Comparator<Book>() {
            @Override
            public int compare(Book first, Book second) {
                if (sortMode == SORT_TITLE) {
                    return first.getTitle().compareToIgnoreCase(second.getTitle());
                }
                if (sortMode == SORT_YEAR) {
                    // Сначала книги с более поздним годом издания.
                    return second.getYear() - first.getYear();
                }
                // SORT_NEW: сначала недавно добавленные.
                return Long.compare(second.getCreatedAt(), first.getCreatedAt());
            }
        });
        adapter.setBooks(result);

        emptyView.setVisibility(result.isEmpty() ? View.VISIBLE : View.GONE);
        emptyView.setText(searchQuery.isEmpty()
                ? R.string.empty_library_hint
                : R.string.empty_search_hint);
    }
    //по названию и автору
    private boolean matchesSearch(Book book) {
        if (searchQuery.isEmpty()) {
            return true;
        }
        String query = searchQuery.toLowerCase();
        return book.getTitle().toLowerCase().contains(query)
                || book.getAuthor().toLowerCase().contains(query);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.actionSearch) {
            showSearchDialog();
            return true;
        }
        if (id == R.id.actionSort) {
            showSortDialog();
            return true;
        }
        if (id == R.id.actionStats) {
            showStatsDialog();
            return true;
        }
        if (id == R.id.actionAbout) {
            showAboutDialog();
            return true;
        }
        if (id == R.id.actionLogout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void logout() {
        Session.clear(this);
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.action_about)
                .setMessage("LiteraryCritic - дневник чтения и рецензий")
                .setPositiveButton("ОК", null)
                .show();
    }

    private void showStatsDialog() {
        int planned = 0;
        int reading = 0;
        int read = 0;

        for (Book book : allBooks) {
            if (book.getStatus() == Book.STATUS_READING) {
                reading++;
            } else if (book.getStatus() == Book.STATUS_READ) {
                read++;
            } else {
                planned++;
            }
        }

        new AlertDialog.Builder(this)
                .setTitle(R.string.action_stats)
                .setMessage("Всего: " + allBooks.size()
                        + "\nВ планах: " + planned
                        + "\nЧитаю: " + reading
                        + "\nПрочитано: " + read)
                .setPositiveButton("ОК", null)
                .show();
    }

    private void showSortDialog() {
        String[] options = {"По названию", "По году", "Сначала новые"};

        new AlertDialog.Builder(this)
                .setTitle(R.string.action_sort)
                .setSingleChoiceItems(options, sortMode, (dialog, which) -> {
                    sortMode = which;
                    showBooks();
                    dialog.dismiss();
                })
                .show();
    }

    private void showSearchDialog() {
        EditText input = new EditText(this);
        input.setText(searchQuery);
        input.setHint("Название или автор");
        new AlertDialog.Builder(this)
                .setTitle(R.string.action_search)
                .setView(input)
                .setPositiveButton("Найти", (dialog, which) -> {
                    searchQuery = input.getText().toString().trim();
                    showBooks();
                })
                .setNegativeButton("Сбросить", (dialog, which) -> {
                    searchQuery = "";
                    showBooks();
                })
                .show();
    }


}