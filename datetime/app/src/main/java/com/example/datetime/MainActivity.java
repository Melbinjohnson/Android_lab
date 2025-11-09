package com.example.datetime;

import android.os.Bundle;
import android.view.View;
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

    Button btn;
    TextView d, t, tr;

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

        btn=findViewById(R.id.btn);
        d=findViewById(R.id.d);
        t=findViewById(R.id.t);
        tr=findViewById(R.id.tr);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Date now =new Date();

                String date=new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(now);
                String time=new SimpleDateFormat("HH:mm:ss",Locale.getDefault()).format(now);

                d.setText("Date: "+date);
                t.setText("Time: "+time);
                tr.setText(now.toString());
            }
        });
    }
}