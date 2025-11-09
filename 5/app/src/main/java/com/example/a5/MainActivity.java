package com.example.a5;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText e1, e2;
    TextView t;
    Button b1, b2 ,b3, b4;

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
        t = findViewById(R.id.t);
        b1 = findViewById(R.id.b1);
        b2 = findViewById(R.id.b2);
        b3 = findViewById(R.id.b3);
        b4 = findViewById(R.id.b4);

        b1.setOnClickListener(view -> c('+'));
        b2.setOnClickListener(view -> c('-'));
        b3.setOnClickListener(view -> c('*'));
        b4.setOnClickListener(view -> c('/'));

    }
    private void c(char o) {
        try {
            double n1 = Double.parseDouble(e1.getText().toString());
            double n2 = Double.parseDouble(e2.getText().toString());
            double r = 0;
            switch (o) {
                case '+' : r = n1+n2; break;
                case '-' : r = n1-n2; break;
                case '*' : r = n1*n2; break;
                case '/' : r = n1/n2; break;
            }
            t.setText(String.valueOf(r));
        }catch (NumberFormatException e){
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();

        }
    }
}