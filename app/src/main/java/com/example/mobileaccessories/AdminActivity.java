package com.example.mobileaccessories;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class AdminActivity extends AppCompatActivity {

    private EditText editName;
    private Button btnAdd, btnUpdate, btnDelete, btnReset, btnClose;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        initViews();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnAdd.setOnClickListener(v -> {
            String name = editName.getText().toString();
            if (!name.isEmpty()) {
                Toast.makeText(this, "added: " + name, Toast.LENGTH_SHORT).show();
            } else {
                editName.setError(" please enter your name");
            }
        });

        btnReset.setOnClickListener(v -> {
            editName.setText("");
        });

        btnClose.setOnClickListener(v -> {
            finish();
        });

    }

    private void initViews() {
        editName = findViewById(R.id.editName);
        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnReset = findViewById(R.id.btnReset);
        btnClose = findViewById(R.id.btnClose);
        recyclerView = findViewById(R.id.recyclerView);
    }
}