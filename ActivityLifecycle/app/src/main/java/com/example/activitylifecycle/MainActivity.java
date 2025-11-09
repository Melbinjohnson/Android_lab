package com.example.activitylifecycle;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

        TextView t1, t2, t3, t4, t5, t6, t7, t8;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            t1=findViewById(R.id.t1);
            t2=findViewById(R.id.t2);
            t3=findViewById(R.id.t3);
            t4=findViewById(R.id.t4);
            t5=findViewById(R.id.t5);
            t6=findViewById(R.id.t6);
            t7=findViewById(R.id.t7);
            t8=findViewById(R.id.t8);

            Toast.makeText(this, "onCreate", Toast.LENGTH_SHORT).show();
            t2.setText("onCreate");
        }

        @Override
        protected void onStart() {
            super.onStart();
            Toast.makeText(this, "onStart", Toast.LENGTH_SHORT).show();
            t3.setText("onStart");
        }

        @Override
        protected void onResume() {
            super.onResume();
            Toast.makeText(this, "onResume", Toast.LENGTH_SHORT).show();
            t4.setText("onResume");
        }

        @Override
        protected void onPause() {
            super.onPause();
            Toast.makeText(this, "onPause", Toast.LENGTH_SHORT).show();
            t5.setText("onPause");
        }

        @Override
        protected void onStop() {
            super.onStop();
            Toast.makeText(this, "onStop", Toast.LENGTH_SHORT).show();
            t6.setText("onStop");
        }

        @Override
        protected void onRestart() {
            super.onRestart();
            Toast.makeText(this, "onRestart", Toast.LENGTH_SHORT).show();
            t7.setText("onRestart");
        }

        @Override
        protected void onDestroy() {
            super.onDestroy();
            Toast.makeText(this, "onDestroy", Toast.LENGTH_SHORT).show();
            t8.setText("onDestroy");
        }

    }
