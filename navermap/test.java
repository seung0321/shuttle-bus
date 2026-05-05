package com.example.navermap;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class test extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test);

        Button passengerButton = findViewById(R.id.passengerButton);
        Button adminButton = findViewById(R.id.adminButton);

        passengerButton.setOnClickListener(v -> {
            // 승객용 액티비티로 이동하는 인텐트
            Intent intent = new Intent(test.this, PassengerActivity.class);
            startActivity(intent);
        });

        adminButton.setOnClickListener(v -> {
            // 관리자 모드 액티비티로 이동하는 인텐트
            Intent intent = new Intent(test.this, AdminActivity.class);
            startActivity(intent);
        });
    }
}
