package com.example.navermap;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Date;

public class AdminActivity extends AppCompatActivity {
    private EditText titleEditText;
    private EditText contentEditText;
    private Button addButton;
    private Button appendButton1;
    private Button appendButton2;
    private Button appendButton3;
    private Button appendButton4;
    private Button appendButton5;
    private Button appendButton6;
    private Button appendButton7;
    private FirebaseFirestore db;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        titleEditText = findViewById(R.id.titleEditText);
        contentEditText = findViewById(R.id.contentEditText);
        addButton = findViewById(R.id.addButton);
        appendButton1 = findViewById(R.id.appendButton1);
        appendButton2 = findViewById(R.id.appendButton2);
        appendButton3 = findViewById(R.id.appendButton3);
        appendButton4 = findViewById(R.id.appendButton4);
        appendButton5 = findViewById(R.id.appendButton5);
        appendButton6 = findViewById(R.id.appendButton6);
        appendButton7 = findViewById(R.id.appendButton7);

        // Firebase Firestore 초기화
        db = FirebaseFirestore.getInstance();
        // SharedPreferences 초기화
        sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);

        // SharedPreferences에서 선택된 노선 불러오기
        loadSelectedRouteAndSetButton();

        // 클릭 리스너 설정
        addButton.setOnClickListener(v -> addNotice());
        appendButton1.setOnClickListener(v -> appendTextToContent("3분"));
        appendButton2.setOnClickListener(v -> appendTextToContent("5분"));
        appendButton3.setOnClickListener(v -> appendTextToContent("지연"));
        appendButton4.setOnClickListener(v -> appendTextToContent("10분"));
        appendButton5.setOnClickListener(v -> appendTextToContent("15분"));
        appendButton6.setOnClickListener(v -> appendTextToContent("빨리 도착"));
        appendButton7.setOnClickListener(v -> appendSelectedRouteToTitle());

        String selectedRoute = getIntent().getStringExtra("selectedRoute");
        if (selectedRoute != null && !selectedRoute.isEmpty()) {
            titleEditText.setText(selectedRoute);
        }

    }

    // SharedPreferences에서 선택된 노선 이름을 불러와 버튼에 설정하는 메서드
    private void loadSelectedRouteAndSetButton() {
        String selectedRoute = sharedPreferences.getString("selectedRoute", "");
        if (!TextUtils.isEmpty(selectedRoute)) {
            appendButton7.setText("노선: " + selectedRoute);
        } else {
            appendButton7.setText("노선 선택 안 됨");
        }
    }

    // 제목에 선택된 노선 이름을 추가하는 메서드
    private void appendSelectedRouteToTitle() {
        String selectedRoute = sharedPreferences.getString("selectedRoute", "");
        if (!TextUtils.isEmpty(selectedRoute)) {
            titleEditText.setText(selectedRoute);  // 선택된 노선을 제목에 추가
        } else {
            Toast.makeText(this, "선택된 노선이 없습니다.", Toast.LENGTH_SHORT).show();
        }
    }

    // 선택된 노선을 불러와서 버튼에 설정하는 메서드


    private void addNotice() {
        String title = titleEditText.getText().toString().trim();
        String content = contentEditText.getText().toString().trim();
        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(content)) {
            Toast.makeText(this, "모든 필드를 채워주세요", Toast.LENGTH_SHORT).show();
            return;
        }

        // 현재 시간을 timestamp로 사용
        Date date = new Date();
        Timestamp timestamp = new Timestamp(date);

        // 공지사항 객체 생성
        Notice notice = new Notice(title, content, timestamp);

        // Firebase Firestore에 공지사항 추가
        db.collection("notices")
                .add(notice)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "공지사항이 성공적으로 추가되었습니다", Toast.LENGTH_SHORT).show();
                    titleEditText.setText("");
                    contentEditText.setText("");
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "공지사항 추가 실패", Toast.LENGTH_SHORT).show();
                    Log.e("AdminActivity", "문서 추가 중 오류 발생", e);
                });
    }

    private void appendTextToContent(String text) {
        String currentContent = contentEditText.getText().toString();
        contentEditText.setText(currentContent + " " + text);
    }

    private void appendTextToTitle(String text) {
        String currentTitle = titleEditText.getText().toString();
        titleEditText.setText(currentTitle + " " + text);
    }

    // 사용자가 선택한 노선을 SharedPreferences에 저장하는 메서드
    private void saveSelectedRoute(String route) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("selectedRoute", route);
        editor.apply();
    }
}