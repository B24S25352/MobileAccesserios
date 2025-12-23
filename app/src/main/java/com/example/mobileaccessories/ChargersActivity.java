package com.example.mobileaccessories;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ChargersActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.Chargers);

        TextView textView = findViewById(R.id.teChargers);

        if (textView != null) {
            textView.setText("Chargers Page");
        }
    }
}