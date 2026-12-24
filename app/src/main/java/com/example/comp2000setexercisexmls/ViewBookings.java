package com.example.comp2000setexercisexmls;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewBookings extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_view_bookings);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btnEditBooking1).setOnClickListener(v -> {
            Intent intent = new Intent(this, EditBooking.class);
            startActivity(intent);
        });

        findViewById(R.id.btnEditBooking2).setOnClickListener(v -> {
            Intent intent = new Intent(this, EditBooking.class);
            startActivity(intent);
        });

        findViewById(R.id.btnEditBooking3).setOnClickListener(v -> {
            Intent intent = new Intent(this, EditBooking.class);
            startActivity(intent);
        });

        findViewById(R.id.btnEditBooking4).setOnClickListener(v -> {
            Intent intent = new Intent(this, EditBooking.class);
            startActivity(intent);
        });

        findViewById(R.id.navBook).setOnClickListener(v -> {
            Intent intent = new Intent(this, BookRoom.class);
            startActivity(intent);
        });
    }
}