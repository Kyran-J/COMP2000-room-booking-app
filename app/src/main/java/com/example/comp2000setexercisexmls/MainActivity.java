package com.example.comp2000setexercisexmls;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONObject;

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

            String username = ((EditText) findViewById(R.id.etUsername)).getText().toString().trim();
            String password = ((EditText) findViewById(R.id.etPassword)).getText().toString().trim();
            RadioGroup rgRole = findViewById(R.id.rgRole);
            String role = rgRole.getCheckedRadioButtonId() == R.id.rbManager ? "manager" : "employee";

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Enter your username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            String url = "http://10.240.72.28/comp2000/coursework/read_user/25115652/" + Uri.encode(username);

            JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                    response -> {
                JSONObject user = response.optJSONObject("user");
                if (user == null) user = response;

                if (!password.equals(user.optString("password")) || !role.equals(user.optString("usertype"))) {
                    Toast.makeText(this, "Incorrect Login Details", Toast.LENGTH_SHORT).show();
                } else if (role.equals("manager")){
                    //ADD MANAGER SCREENS HERE WHEN BUILT
                    Toast.makeText(this, "no managher function yet", Toast.LENGTH_SHORT).show();
                }else {
                    Intent intent = new Intent(this, BookRoom.class);
                    intent.putExtra("username", username);
                    startActivity(intent);
                }
                },
                    error -> {
                boolean notFound = error.networkResponse != null && error.networkResponse.statusCode == 404;
                String message = notFound ? "Incorrect login details" : "Could not login, try again";
                Toast.makeText(this, message, Toast.LENGTH_LONG).show();
                Log.e("API", error.toString());
                    });

            Volley.newRequestQueue(this).add(request);
        });
    }
}