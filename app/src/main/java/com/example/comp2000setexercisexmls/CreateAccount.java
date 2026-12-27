package com.example.comp2000setexercisexmls;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class CreateAccount extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_create_account);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btnBackToLogin).setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btnCreateAccount).setOnClickListener(v -> {
            //Get form data
            String username = ((EditText) findViewById(R.id.etUsername)).getText().toString().trim();
            String password = ((EditText) findViewById(R.id.etPassword)).getText().toString().trim();
            String confirmPwd = ((EditText) findViewById(R.id.etConfirmPassword)).getText().toString().trim();
            String firstName = ((EditText) findViewById(R.id.etFirstName)).getText().toString().trim();
            String lastName = ((EditText) findViewById(R.id.etLastName)).getText().toString().trim();
            String email = ((EditText) findViewById(R.id.etEmail)).getText().toString().trim();
            String contact = ((EditText) findViewById(R.id.etContact)).getText().toString().trim();

            RadioGroup rgRole = findViewById(R.id.rgRole);
            String role = rgRole.getCheckedRadioButtonId() == R.id.rbManager ? "manager" : "employee";

            //check if fields are empty
            if (username.isEmpty() || password.isEmpty()){
                Toast.makeText(this, "Enter a username and password", Toast.LENGTH_SHORT).show();
                return;
            }
            //check if passwords match
            if (!password.equals(confirmPwd)){
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            //build object to pass to API
            JSONObject user = new JSONObject();
            try{
                user.put("username", username);
                user.put("password", password);
                user.put("firstname", firstName);
                user.put("lastname", lastName);
                user.put("email", email);
                user.put("contact", contact);
                user.put("usertype", role);
            } catch (JSONException e){
                Log.e("API", "Could not build user", e);
                return;
            }

            //send JSON to API
            String url = "http://10.240.72.28/comp2000/coursework/create_user/25115652";

            JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, user,
                    response -> {
                Toast.makeText(this, "Account created", Toast.LENGTH_SHORT).show();
                finish();
                    },
                    error -> Log.e("API", error.toString()));

            Volley.newRequestQueue(this).add(request);

            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });
    }
}