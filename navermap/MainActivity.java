package com.example.navermap;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationManagerCompat;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {
    SharedPreferences.Editor auto_editor;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //알림 설정
        if (NotificationManagerCompat.from(this).areNotificationsEnabled()) {
            // 알림 허용됨
        } else { // 알림 허용 안된 경우
            // 알림 권한 요청
            Intent intent = new Intent();
            intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            Uri uri = Uri.fromParts("package", getPackageName(), null);
            intent.setData(uri);
            startActivity(intent);
        }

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
        LinearLayout top_bar_right_item = findViewById(R.id.top_bar_right_item);

        top_bar_right_item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mAuth = FirebaseAuth.getInstance();

                // auto_login의 SharedPreferences 인스턴스 가져오기
                SharedPreferences auto_prefs = getSharedPreferences("auto_login", MODE_PRIVATE);

                // 이전에 로그인 한 기록 존재 시
                if(auto_prefs.contains("email")&&auto_prefs.contains("pwd")){
                    // Preferences에서 email, password 불러오기
                    String auto_email = auto_prefs.getString("email", "");
                    String auto_pwd = auto_prefs.getString("pwd", "");

                    //자동로그인
                    mAuth.signInWithEmailAndPassword(auto_email, auto_pwd)
                            .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                                @Override
                                public void onSuccess(AuthResult authResult) {
                                    // 로그인 성공 시
                                    FirebaseUser user = mAuth.getCurrentUser();
                                    if (user != null) {
                                        Intent intent = new Intent(MainActivity.this, BusRoute.class);
                                        startActivity(intent);
                                        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                                    } else {
                                        Toast.makeText(MainActivity.this, "사용자 정보를 가져올 수 없습니다.", Toast.LENGTH_SHORT).show();
                                    }
                                }
                            });
                }
                else{
                    Intent intent = new Intent(MainActivity.this, Login.class);
                    startActivity(intent);
                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                }
            }
        });

        // 메인버튼 top_bar_right_item
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 천안역 버튼이 클릭되었을 때 처리할 내용
                Intent intent = new Intent(MainActivity.this, Cheonanline.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 천안터미널 버튼이 클릭되었을 때 처리할 내용
                Intent intent = new Intent(MainActivity.this, CheonanTerminalline.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 천안아산역 버튼이 클릭되었을 때 처리할 내용
                Intent intent = new Intent(MainActivity.this, Asanline.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 천안캠퍼스 버튼이 클릭되었을 때 처리할 내용
                Intent intent = new Intent(MainActivity.this, Cheonancamline.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 온양온천역 버튼이 클릭되었을 때 처리할 내용
                Intent intent = new Intent(MainActivity.this, Onyangline.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        //하단버튼
        bottom_bar_item1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 홈 화면으로 이동
                Intent intent = new Intent(MainActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
                startActivity(intent);
            }
        });

        bottom_bar_item2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 시간표 화면으로 이동
                Intent intent = new Intent(MainActivity.this, linetime.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
                startActivity(intent);
            }
        });

        bottom_bar_item3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 게시판 화면으로 이동
                Intent intent = new Intent(MainActivity.this, PassengerActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
                startActivity(intent);
            }
        });

        bottom_bar_item4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 게시판 화면으로 이동
                Intent intent = new Intent(MainActivity.this,Ben.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
                startActivity(intent);
            }
        });
    }
}