package com.example.sqlproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    EditText etUsername, etPassword;
    Button btnRegister;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);
        dbHelper = new DatabaseHelper(this);

        btnRegister.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()){
                Toast.makeText(this,"Please fill all fields",Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(RegisterActivity.this,ProfileActivity.class);
            intent.putExtra("USERNAME",username);
            startActivity(intent);
            finish();

            if (dbHelper.addUser(username,password)){
                Toast.makeText(this,"Registration successful",Toast.LENGTH_SHORT).show();
                intent = new Intent(RegisterActivity.this, ProfileActivity.class);
                intent.putExtra("USERNAME",username);
                startActivity(intent);
                finish();
            }else {
                Toast.makeText(this,"Registration failed",Toast.LENGTH_SHORT).show();
            }

        });
    }
}
