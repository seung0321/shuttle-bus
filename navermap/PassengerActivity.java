package com.example.navermap;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class PassengerActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private FirebaseFirestore db;
    private List<Notice> noticeList;
    private NoticeAdapter noticeAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_passenger);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        noticeList = new ArrayList<>();
        noticeAdapter = new NoticeAdapter(noticeList);
        recyclerView.setAdapter(noticeAdapter);

        // Firebase Firestore 초기화
        db = FirebaseFirestore.getInstance();

        // Firebase Firestore에서 공지사항 데이터를 가져와서 표시
        loadNotices();
    }

    private void loadNotices() {
        db.collection("notices")
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        noticeList.clear();
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String title = document.getString("title");
                            String content = document.getString("content");
                            Timestamp timestamp = document.getTimestamp("timestamp"); // Timestamp 가져오기
                            Notice notice = new Notice(title, content, timestamp); // timestamp도 Notice에 추가
                            noticeList.add(notice);
                        }
                        noticeAdapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(PassengerActivity.this, "Failed to load notices.", Toast.LENGTH_SHORT).show();
                        Log.e("PassengerActivity", "Error loading notices", task.getException());
                    }
                });
    }
}