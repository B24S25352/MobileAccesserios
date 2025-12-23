package com.example.mobileaccessories;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
public class CoversActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.Covers);
        TextView textView = findViewById(R.id.Covers); //
        textView.setText("Covers page");
    }
}