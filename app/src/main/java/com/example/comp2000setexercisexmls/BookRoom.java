package com.example.comp2000setexercisexmls;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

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

        List<Room> rooms = Room.getAllRooms();

        RecyclerView rvRooms = findViewById(R.id.rvRooms);
        rvRooms.setLayoutManager(new LinearLayoutManager(this));
        rvRooms.setAdapter(new RoomAdapter(rooms, room -> {
            Intent intent = new Intent(this, RequestRoom.class);
            intent.putExtra("roomId", room.id);
            intent.putExtra("roomName", room.name);
            intent.putExtra("username", getIntent().getStringExtra("username"));
            startActivity(intent);
        }));

        ((TextView) findViewById(R.id.tvResultsCount)).setText(rooms.size() + " rooms available");
        };
    }
