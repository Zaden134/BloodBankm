package com.example.bloodbank_search;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;

public class SearchActivity extends AppCompatActivity {

    Spinner spinnerBloodGroup;
    Button btnSearch, btnBack;
    TextView tvResult;

    HashMap<String, String> bloodStock;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        spinnerBloodGroup = findViewById(R.id.spinnerBloodType);
        btnSearch = findViewById(R.id.btnCheck);
        btnBack = findViewById(R.id.btnBack);
        tvResult = findViewById(R.id.tvResult);

        // Dữ liệu mẫu
        bloodStock = new HashMap<>();
        bloodStock.put("A+", "Có sẵn 15 đơn vị");
        bloodStock.put("A-", "Có sẵn 7 đơn vị");
        bloodStock.put("B+", "Hết hàng");
        bloodStock.put("B-", "Có sẵn 5 đơn vị");
        bloodStock.put("AB+", "Có sẵn 10 đơn vị");
        bloodStock.put("AB-", "Có sẵn 2 đơn vị");
        bloodStock.put("O+", "Có sẵn 20 đơn vị");
        bloodStock.put("O-", "Hết hàng");

        // Spinner nhóm máu
        String[] bloodGroups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, bloodGroups);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBloodGroup.setAdapter(adapter);

        // Nút kiểm tra
        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedBlood = spinnerBloodGroup.getSelectedItem().toString();
                String result = bloodStock.get(selectedBlood);

                if (result != null) {
                    tvResult.setText("Nhóm máu " + selectedBlood + ": " + result);
                    if (result.contains("Hết")) {
                        tvResult.setTextColor(Color.RED);
                    } else {
                        tvResult.setTextColor(Color.GREEN);
                    }
                } else {
                    tvResult.setText("Không tìm thấy dữ liệu");
                    tvResult.setTextColor(Color.GRAY);
                }
            }
        });

        // Nút quay lại
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Trở về màn hình chính
            }
        });
    }
}
