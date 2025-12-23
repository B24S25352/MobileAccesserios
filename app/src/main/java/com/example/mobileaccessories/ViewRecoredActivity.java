package com.example.mobileaccessories;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ViewRecordsActivity extends AppCompatActivity {
    TextView recordsTextView;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_records);

        recordsTextView = findViewById(R.id.recordsTextView);
        db = openOrCreateDatabase("QuantityDB", MODE_PRIVATE, null);

        displayRecords();
    }

    private void displayRecords() {
        Cursor c = db.rawQuery("SELECT * FROM Quantity", null);
        if (c.getCount() == 0) {
            recordsTextView.setText("No data available.");
            return;
        }

        StringBuilder builder = new StringBuilder();
        while (c.moveToNext()) {
            builder.append("ID: ").append(c.getInt(0)).append("\n")
                    .append("Name: ").append(c.getString(1)).append("\n")
                    .append("Days: ").append(c.getInt(2)).append("\n")
                    .append("Total: ").append(c.getDouble(4)).append(" OMR\n")
                    .append("--------------------------\n");
        }
        c.close();
        recordsTextView.setText(builder.toString());
    }
}