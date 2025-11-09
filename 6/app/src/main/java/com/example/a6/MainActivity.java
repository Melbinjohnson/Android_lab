package com.example.a6;

import static java.lang.String.format;
import static java.util.TimeZone.getDefault;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    TextView t1, t2, t3;
    Button b;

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

        t1 = findViewById(R.id.t1);
        t2 = findViewById(R.id.t2);
        t3 = findViewById(R.id.t3);
        b = findViewById(R.id.b);

        b.setOnClickListener(v -> {
            Date now = new Date();
            String dateFormat = new SimpleDateFormat("dd:MM:yyyy", Locale.getDefault()).format(now);
            String timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(now);

            t1.setText("Date: "+ dateFormat);
            t2.setText("Time: "+ timeFormat);
            t3.setText(now.toString());

        });

    }
}