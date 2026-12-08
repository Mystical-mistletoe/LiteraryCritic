package com.example.literarycritic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private EditText loginInput;
    private EditText passwordInput;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        db = new DatabaseHelper(this);
        db.seedDemoData();
        
        // Если уже вошли - сразу в библиотеку.
        if (Session.isLoggedIn(this)) {
            openMain();
            return;
        }
        setContentView(R.layout.activity_login);

        loginInput = findViewById(R.id.loginInput);
        passwordInput = findViewById(R.id.passwordInput);
        Button loginButton = findViewById(R.id.loginButton);
        Button registerButton = findViewById(R.id.registerButton);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                login();
            }
        });

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                register();
            }
        });
    }

    private void register() {
        String username = loginInput.getText().toString().trim();
        String password = passwordInput.getText().toString();
        if (username.length() < 3 || password.length() < 4) {
            Toast.makeText(this, R.string.register_short, Toast.LENGTH_SHORT).show();
            return;
        }
        if (password.length() < 8) {
            Toast.makeText(this, R.string.register_password_short, Toast.LENGTH_SHORT).show();
            return;
        }
        long userId = db.registerUser(username, password);
        if (userId <= 0) {
            // insert() -1 - логин уже занят.
            Toast.makeText(this, R.string.register_exists, Toast.LENGTH_SHORT).show();
            return;
        }
        Session.save(this, userId, username);
        Toast.makeText(this, R.string.register_success, Toast.LENGTH_SHORT).show();
        openLibrary();
    }
    //открытие главного экрана, закрывает экран входа
    private void openLibrary() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    private void login() {
        String username = loginInput.getText().toString().trim();
        String password = passwordInput.getText().toString();
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, R.string.login_empty, Toast.LENGTH_SHORT).show();
            return;
        }

        long userId = db.login(username, password);
        if (userId <= 0) {
            Toast.makeText(this, R.string.login_error, Toast.LENGTH_SHORT).show();
            return;
        }

        Session.save(this, userId, username);
        openLibrary();
    }

    private void openMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}