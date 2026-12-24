package com.example.comp2000setexercisexmls;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class BookRoom extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_book_room);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.navMyBookings).setOnClickListener(v -> {
            Intent intent = new Intent(this, ViewBookings.class);
            startActivity(intent);
        });

        findViewById(R.id.btnSelectRoom1).setOnClickListener(v -> {
            Intent intent = new Intent(this, RequestRoom.class);
            intent.putExtra("roomName", "Room 1");
            startActivity(intent);
        });

        findViewById(R.id.btnSelectRoom2).setOnClickListener(v -> {
            Intent intent = new Intent(this, RequestRoom.class);
            intent.putExtra("roomName", "Room 2");
            startActivity(intent);
        });
    }
}