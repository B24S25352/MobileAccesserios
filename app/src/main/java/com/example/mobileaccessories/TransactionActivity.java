package com.example.mobileaccessories;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class TransactionActivity extends AppCompatActivity {
    EditText etId, etName, etProType, etPrice, etTotal;
    Button btnAdd, btnUpdate, btnDelete, btnView, btnReset, btnCalculate, btnClose;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction);

        initViews();
        db = openOrCreateDatabase("InventoryDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS quantity(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, ProType INTEGER, Price REAL, total REAL)");

        btnCalculate.setOnClickListener(v -> calculateTotal());
        btnAdd.setOnClickListener(v -> insertRecord());
        btnView.setOnClickListener(v -> viewRecords());
        btnReset.setOnClickListener(v -> resetFields());
        btnClose.setOnClickListener(v -> finish());
    }

    private void initViews() {
        etId = findViewById(R.id.et_id);
        etName = findViewById(R.id.et_name);
        etProType = findViewById(R.id.et_ProType);
        etPrice = findViewById(R.id.et_Price);
        etTotal = findViewById(R.id.et_total);

        btnAdd = findViewById(R.id.btn_add);
        btnCalculate = findViewById(R.id.btn_calculate);
        btnView = findViewById(R.id.btn_view);
        btnReset = findViewById(R.id.btn_reset);
        btnClose = findViewById(R.id.btn_close);
    }

    private void calculateTotal() {
        String proTypeStr = etProType.getText().toString();
        String priceStr = etPrice.getText().toString();

        if (!proTypeStr.isEmpty() && !priceStr.isEmpty()) {
            double proType = Double.parseDouble(proTypeStr);
            double price = Double.parseDouble(priceStr);

            double total = proType * price;
            etTotal.setText(String.valueOf(total));
        } else {
            Toast.makeText(this, "Please enter Quantity and Price", Toast.LENGTH_SHORT).show();
        }
    }

    private void insertRecord() {
        String name = etName.getText().toString();
        String proTypeStr = etProType.getText().toString();
        String priceStr = etPrice.getText().toString();

        if (name.isEmpty() || proTypeStr.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double proType = Double.parseDouble(proTypeStr);
        double price = Double.parseDouble(priceStr);
        double total = proType * price;

        db.execSQL("INSERT INTO quantity(name, ProType, Price, total) VALUES(?,?,?,?)",
                new Object[]{name, proType, price, total});

        Toast.makeText(this, "Record Added Successfully", Toast.LENGTH_SHORT).show();
        resetFields();
    }

    private void viewRecords() {
        Cursor c = db.rawQuery("SELECT * FROM quantity", null);
        if (c.getCount() == 0) {
            Toast.makeText(this, "No Records Found", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder builder = new StringBuilder();
        while (c.moveToNext()) {
            builder.append("ID: ").append(c.getInt(0))
                    .append("\nName: ").append(c.getString(1))
                    .append("\nTotal: ").append(c.getDouble(4))
                    .append("\n-----------\n");
        }
        c.close();
        new AlertDialog.Builder(this)
                .setTitle("Inventory Records")
                .setMessage(builder.toString())
                .setPositiveButton("OK", null)
                .show();
    }

    private void resetFields() {
        etId.setText("");
        etName.setText("");
        etProType.setText("");
        etPrice.setText("");
        etTotal.setText("");
    }
}