package com.example.mobileaccessories;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
public class HeadphoneActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.Headphone);
        TextView textView = findViewById(R.id.Headphone);
        textView.setText("Headphone Pages");
    }
}