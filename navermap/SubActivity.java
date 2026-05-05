package com.example.navermap;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class SubActivity extends AppCompatActivity {

    private Button Bline1;
    private Button Bline2;
    private Button Bline3;
    private Button Bline4;
    private Button Bline5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sub);


        Bline1 =findViewById(R.id.Bline1);
        Bline1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =new Intent(SubActivity.this,Cheonanline.class);
                startActivity(intent);
            }
        });

        Bline2 =findViewById(R.id.Bline2);
        Bline2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =new Intent(SubActivity.this,Asanline.class);
                startActivity(intent);
            }
        });

        Bline3 =findViewById(R.id.Bline3);
        Bline3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =new Intent(SubActivity.this,CheonanTerminalline.class);
                startActivity(intent);
            }
        });

        Bline4 =findViewById(R.id.Bline4);
        Bline4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =new Intent(SubActivity.this,Onyangline.class);
                startActivity(intent);
            }
        });

        Bline5 =findViewById(R.id.Bline5);
        Bline5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =new Intent(SubActivity.this,Cheonancamline.class);
                startActivity(intent);
            }
        });


    }
}