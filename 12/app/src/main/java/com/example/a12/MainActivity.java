package com.example.a12;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        b = findViewById(R.id.b);
        b.setOnClickListener(view -> alert());
    }
    protected void alert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Exit app");
        builder.setMessage("Are you sure you want to exit");
        builder.setPositiveButton("Yes", (dialog, i) -> {
            Toast.makeText(this, "Exiting....", Toast.LENGTH_SHORT).show();
            finish();
        });

        builder.setNegativeButton("No", (dialogInterface, i) -> {
            Toast.makeText(this, "Cancled", Toast.LENGTH_SHORT).show();
            dialogInterface.dismiss();
        });

        builder.setNeutralButton("Cancle", (dialogInterface, i) -> {
            Toast.makeText(this, "Cancled", Toast.LENGTH_SHORT).show();
        });

        builder.create().show();
    }
}