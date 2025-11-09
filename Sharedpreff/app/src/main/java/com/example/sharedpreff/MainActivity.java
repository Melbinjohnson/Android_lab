package com.example.sharedpreff;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText etUsername, etAge;
    private Button btnSave;
    private TextView tvSavedData;

    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "UserPrefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_AGE = "age";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etAge = findViewById(R.id.etAge);
        btnSave = findViewById(R.id.btnSave);
        tvSavedData = findViewById(R.id.tvSavedData);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        loadUserData();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveUserData();
            }
        });
    }

    private void saveUserData() {
        String username = etUsername.getText().toString();
        int age = 0;
        try {
            age = Integer.parseInt(etAge.getText().toString());
        } catch (NumberFormatException e) {
            etAge.setError("Enter a valid number");
            return;
        }

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_USERNAME, username);
        editor.putInt(KEY_AGE, age);
        editor.apply();

        loadUserData();
    }

    private void loadUserData() {
        String username = sharedPreferences.getString(KEY_USERNAME, "");
        int age = sharedPreferences.getInt(KEY_AGE, 0);

        if (!username.isEmpty() && age != 0) {
            tvSavedData.setText("Username: " + username + "\nAge: " + age);
        } else {
            tvSavedData.setText("Saved Data will appear here");
        }
    }
}
