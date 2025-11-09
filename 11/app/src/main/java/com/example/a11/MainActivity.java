package com.example.a11;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText e1, e2;
    Button b;
    TextView t;

    SharedPreferences sharedPreferences;
    //public static final String PREF_NAME = "UserData";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        e1 = findViewById(R.id.e1);
        e2 = findViewById(R.id.e2);
        b = findViewById(R.id.b);
        t = findViewById(R.id.t);

        sharedPreferences = getSharedPreferences("PREF_NAME", MODE_PRIVATE);
        loadData();
        b.setOnClickListener(v -> {
            String a = e1.getText().toString();
            String b = e2.getText().toString();

            saveData(a ,b);
        });
    }

    protected void loadData() {
        String n = sharedPreferences.getString("name", null);
        String a = sharedPreferences.getString("age", null);
        t.setText("Name: "+ n + "\n Age: "+ a );
    }

    protected void saveData(String name ,String age){
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("name", name);
        editor.putString("age", age);
        editor.apply();



    }
}