package com.example.mobileaccessories;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    EditText editEmail, editPassword;
    Button btnLogin;
    TextView textRegister;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        btnLogin = findViewById(R.id.btnLogin);
        textRegister = findViewById(R.id.textRegister);
        dbHelper = new DBHelper(this);

        btnLogin.setOnClickListener(view -> {
            String email = editEmail.getText().toString().trim();
            String password = editPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            } else {
                if (checkUser(email, password)) {
                    if (email.equals("admin@gmail.com")) {
                        startActivity(new Intent(this, AdminActivity.class));
                    } else {
                        Intent intent = new Intent(this, MainActivity.class);
                        intent.putExtra("username", email);
                        startActivity(intent);
                    }
                    finish();
                } else {
                    Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                }
            }
        });

        textRegister.setOnClickListener(v -> startActivity(new Intent(this, activity_registr.class)));
    }

    private boolean checkUser(String email, String password) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DBHelper.TABLE_NAME, null,
                DBHelper.COL_EMAIL + "=? AND " + DBHelper.COL_PASSWORD + "=?",
                new String[]{email, password}, null, null, null);
        boolean result = cursor.moveToFirst();
        cursor.close();
        return result;
    }
}