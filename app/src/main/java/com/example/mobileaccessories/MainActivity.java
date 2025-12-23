package com.example.mobileaccessories;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnCharges, btnCovers, btnHeadPhones, btntransaction;
    TextView textWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textWelcome = findViewById(R.id.textWelcome);
        btnCharges = findViewById(R.id.btnDestinations);
        btnCovers = findViewById(R.id.btnEvents);
        btnHeadPhones = findViewById(R.id.btnHotels);
        btntransaction = findViewById(R.id.btntransaction);

        String username = getIntent().getStringExtra("username");
        textWelcome.setText(username != null ? "Welcome, " + username + "!" : "Welcome!");

        btnCharges.setOnClickListener(v -> startActivity(new Intent(this, ChargersActivity.class))) ;
        btnHeadPhones.setOnClickListener(v -> startActivity(new Intent(this, HeadphoneActivity.class)));
        btnCovers.setOnClickListener(v -> startActivity(new Intent(this, CoversActivity.class)));
        btntransaction.setOnClickListener(v -> startActivity(new Intent(this, TransactionActivity.class)));
    }
}