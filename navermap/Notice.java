package com.example.navermap;
import com.google.firebase.Timestamp;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Notice {
    private String title;
    private String content;
    private Timestamp timestamp;

    // 기본 생성자
    public Notice() {
        // Default constructor required for Firestore
    }

    // 생성자 - title, content, timestamp를 모두 받는 생성자
    public Notice(String title, String content, Timestamp timestamp) {
        this.title = title;
        this.content = content;
        this.timestamp = timestamp;
    }

    // Getter 및 Setter 메서드는 필요에 따라 추가할 수 있습니다.

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }
    public String getTimestampString() {
        if (timestamp != null) {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
            Date date = timestamp.toDate();
            return formatter.format(date);
        } else {
            return ""; // 또는 다른 기본값을 반환할 수 있습니다.
        }
    }
}