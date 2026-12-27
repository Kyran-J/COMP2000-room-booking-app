package com.example.comp2000setexercisexmls;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.tvCreateAccount).setOnClickListener(v -> {
            Intent intent = new Intent(this, CreateAccount.class);
            startActivity(intent);
        });

        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            EditText etUsername = findViewById(R.id.etEmail);
            String url = "http://10.240.72.28/comp2000/coursework/read_user/25115652/"
                    + Uri.encode(etUsername.getText().toString().trim());

            JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                    response -> Log.d("API", response.toString()),
                    error -> Log.e("API", error.toString()));

            Volley.newRequestQueue(this).add(request);

            Intent intent = new Intent(this, BookRoom.class);
            startActivity(intent);
        });
    }
}