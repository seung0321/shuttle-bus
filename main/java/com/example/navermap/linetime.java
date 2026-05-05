package com.example.navermap;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class linetime extends AppCompatActivity {

    private Button linetime1;
    private Button linetime2;
    private Button linetime3;
    private Button linetime4;
    private Button linetime5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_linetime);

        linetime1=findViewById(R.id.linetime1);
        linetime1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =new Intent(linetime.this,Cheonan.class);
                startActivity(intent);
            }
        });

        linetime2=findViewById(R.id.linetime2);
        linetime2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent =new Intent(linetime.this,Asan.class);
                    startActivity(intent);
                }
        });

        linetime3=findViewById(R.id.linetime3);
        linetime3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =new Intent(linetime.this,CheonanTerminal.class);
                startActivity(intent);
            }
        });

        linetime4=findViewById(R.id.linetime4);
        linetime4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =new Intent(linetime.this,Onyang.class);
                startActivity(intent);
            }
        });

        linetime5=findViewById(R.id.linetime5);
        linetime5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =new Intent(linetime.this,Cheonancam.class);
                startActivity(intent);
            }
        });
    }
}