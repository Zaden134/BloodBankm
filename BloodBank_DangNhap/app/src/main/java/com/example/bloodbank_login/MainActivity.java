package com.example.bloodbank_login;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvWelcome;
    Button btnDonor, btnInventory, btnHistory, btnRequests;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnDonor = findViewById(R.id.btnDonor);
        btnInventory = findViewById(R.id.btnInventory);
        btnHistory = findViewById(R.id.btnHistory);
        btnRequests = findViewById(R.id.btnRequests);

        tvWelcome.setText("Chào mừng đến hệ thống quản lý Ngân hàng máu!");

        // Demo clicks
        btnDonor.setOnClickListener(v -> Toast.makeText(this, "Người hiến - demo", Toast.LENGTH_SHORT).show());
        btnInventory.setOnClickListener(v -> Toast.makeText(this, "Kho máu - demo", Toast.LENGTH_SHORT).show());
        btnHistory.setOnClickListener(v -> Toast.makeText(this, "Lịch sử - demo", Toast.LENGTH_SHORT).show());
        btnRequests.setOnClickListener(v -> Toast.makeText(this, "Yêu cầu - demo", Toast.LENGTH_SHORT).show());
    }
}
