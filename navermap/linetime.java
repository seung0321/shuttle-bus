package com.example.navermap;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class linetime extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_linetime);

        // 버튼들의 레이아웃 ID 가져오기
        LinearLayout btn1 = findViewById(R.id.btn1);
        LinearLayout btn2 = findViewById(R.id.btn2);
        LinearLayout btn3 = findViewById(R.id.btn3);
        LinearLayout btn4 = findViewById(R.id.btn4);
        LinearLayout btn5 = findViewById(R.id.btn5);
        LinearLayout bottom_bar_item1 = findViewById(R.id.bottom_bar_item1);
        LinearLayout bottom_bar_item2 = findViewById(R.id.bottom_bar_item2);
        LinearLayout bottom_bar_item3 = findViewById(R.id.bottom_bar_item3);
        LinearLayout bottom_bar_item4 = findViewById(R.id.bottom_bar_item4);
        LinearLayout bottom_bar_item5 = findViewById(R.id.bottom_bar_item5);

        // 메인버튼
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 천안역 버튼이 클릭되었을 때 처리할 내용
                Intent intent = new Intent(linetime.this, Cheonan.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 천안터미널 버튼이 클릭되었을 때 처리할 내용
                Intent intent = new Intent(linetime.this, CheonanTerminal.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 천안아산역 버튼이 클릭되었을 때 처리할 내용
                Intent intent = new Intent(linetime.this, Asan.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 천안캠퍼스 버튼이 클릭되었을 때 처리할 내용
                Intent intent = new Intent(linetime.this, Cheonancam.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 온양온천역 버튼이 클릭되었을 때 처리할 내용
                Intent intent = new Intent(linetime.this, Onyang.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });



        //하단버튼
        bottom_bar_item1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 홈 화면으로 이동
                Intent intent = new Intent(linetime.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
                startActivity(intent);
            }
        });

        bottom_bar_item2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 시간표 화면으로 이동
                Intent intent = new Intent(linetime.this, linetime.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
                startActivity(intent);
            }
        });
    }

}