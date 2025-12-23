package com.example.mobileaccessories;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegistrActivity extends AppCompatActivity {


    private EditText editName, editEmail, editPassword, editConfirmPassword;
    private Spinner languageSpinner;
    private Button btnRegister;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registr);
        initViews();

        setupLanguageSpinner();

        btnRegister.setOnClickListener(v -> {
            handleRegistration();
        });
    }

    private void initViews() {
        editName = findViewById(R.id.editName);
        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        editConfirmPassword = findViewById(R.id.editConfirmPassword);
        languageSpinner = findViewById(R.id.languageSpinner);
        btnRegister = findViewById(R.id.btnRegister);
        dbHelper = new DBHelper(this);
    }

    private void setupLanguageSpinner() {
        String[] languages = {"English", "Arabic"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, languages);
        languageSpinner.setAdapter(adapter);
    }

    private void handleRegistration() {
        String name = editName.getText().toString().trim();
        String email = editEmail.getText().toString().trim();
        String pass = editPassword.getText().toString().trim();
        String confirmPass = editConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email) || TextUtils.isEmpty(pass)) {
            Toast.makeText(this, "Please Fill in All Fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!pass.equals(confirmPass)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isEmailExists(email)) {
            Toast.makeText(this, "This Email is already registered", Toast.LENGTH_SHORT).show();
            return;
        }

        saveUserToDB(name, email, pass, confirmPass);
    }

    private boolean isEmailExists(String email) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DBHelper.TABLE_NAME, null, DBHelper.COL_EMAIL + "=?",
                new String[]{email}, null, null, null);
        boolean exists = (cursor != null && cursor.getCount() > 0);
        if (cursor != null) cursor.close();
        return exists;
    }

    private void saveUserToDB(String name, String email, String pass, String confirmPass) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DBHelper.COL_NAME, name);
        values.put(DBHelper.COL_EMAIL, email);
        values.put(DBHelper.COL_PASSWORD, pass);
        values.put(DBHelper.COL_CONFIRM_PASSWORD, confirmPass);

        long result = db.insert(DBHelper.TABLE_NAME, null, values);
        db.close();

        if (result != -1) {
            Toast.makeText(this, "Successfully Registered", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        } else {
            Toast.makeText(this, "An Error in the Recording,Please Try Again", Toast.LENGTH_SHORT).show();
        }
    }
}