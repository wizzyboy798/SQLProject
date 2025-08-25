package com.example.sqlproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    TextView tvWelcome;
    EditText etNewPassword;
    Button btnUpdate,btnRetrieve;
    DatabaseHelper dbHelper;
    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvWelcome = findViewById(R.id.tvWelcome);
        etNewPassword = findViewById(R.id.etNewPassword);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnRetrieve = findViewById(R.id.btnRetrieve);
        dbHelper = new DatabaseHelper(this);

        username = getIntent().getStringExtra("USERNAME");
        if (username == null){
            Toast.makeText(this,"User not found!",Toast.LENGTH_SHORT).show();
            finish();
        }
        tvWelcome.setText("Welcome," + username + "!");

        btnUpdate.setOnClickListener(v -> {
            String newPassword = etNewPassword.getText().toString().trim();
            if (newPassword.isEmpty()){
                Toast.makeText(this,"Enter new password",Toast.LENGTH_SHORT).show();
                return;
            }

            if (dbHelper.updatePassword(username,newPassword)){
                Toast.makeText(this,"Password updated",Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this,"Update failed",Toast.LENGTH_SHORT).show();
            }
        });

        btnRetrieve.setOnClickListener(v -> {
            User user = dbHelper.getUser(username);
            if (user != null){
                String userInfo = "ID:" + user.getId() +
                        "\nUsername:" + user.getUsername() +
                        "\nPassword:" + user.getPassword();
                Toast.makeText(this, userInfo, Toast.LENGTH_SHORT).show();
            }
        });

    }
}
