package com.example.navermap;

import android.Manifest;
import android.annotation.SuppressLint;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.navermap.databinding.ActivityCheonanTerminalUserBinding;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.FirebaseApp;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.HashMap;
import java.util.Map;

/**
 * An example full-screen activity that shows and hides the system UI (i.e.
 * status bar and navigation/system bar) with user interaction.
 */
public class CheonanTerminalUser extends AppCompatActivity {
    /**
     * Whether or not the system UI should be auto-hidden after
     * {@link #AUTO_HIDE_DELAY_MILLIS} milliseconds.
     */
    private static final boolean AUTO_HIDE = true;

    /**
     * If {@link #AUTO_HIDE} is set, the number of milliseconds to wait after
     * user interaction before hiding the system UI.
     */
    private static final int AUTO_HIDE_DELAY_MILLIS = 3000;

    /**
     * Some older devices needs a small delay between UI widget updates
     * and a change of the status and navigation bar.
     */
    private static final int UI_ANIMATION_DELAY = 300;
    private final Handler mHideHandler = new Handler(Looper.myLooper());
    private View mContentView;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1000;
    String user17, user18, user19, user20, user21, user22, user23, user24;
    Button user17_btn, user18_btn, user19_btn, user20_btn, user21_btn, user22_btn, user23_btn, user24_btn;
    TextView logout, finish;

    // 백그라운드
    private boolean isLocationServiceRunning() {
        ActivityManager activityManager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        if (activityManager != null) {
            for (ActivityManager.RunningServiceInfo service : activityManager.getRunningServices(Integer.MAX_VALUE)) {
                if (MyService.class.getName().equals(service.service.getClassName())) {
                    if (service.foreground) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    private void stopLocationService() {
        if (isLocationServiceRunning()) {
            Intent intent = new Intent(this, MyService.class);
            intent.setAction(MyService.ACTION_STOP_BACKGROUND_SERVICE);
            startForegroundService(intent);
            Toast.makeText(this, "위치 권한 기능을 해제하였습니다.", Toast.LENGTH_SHORT).show();
        }
    }

    // firestore에 현재 user 버튼 사용 상태 업데이트
    void write_userbtn_data(String user, String state){
        //파이어베이스 연동
        FirebaseFirestore mStore = FirebaseFirestore.getInstance();

        Map<String, Object> userMap=new HashMap<>();
        userMap.put(user, state);

        mStore.collection("UserBtn").document("User").set(userMap, SetOptions.merge());
    }

    // Preferences에 어떤 user 선택했는지 저장 후 BusActivity로 이동
    void save_user(String user){
        SharedPreferences.Editor chter_editor = getSharedPreferences("CurrentUser", MODE_PRIVATE).edit();

        // 새로 선택된 user 정보 저장
        chter_editor.putString("user", user);
        chter_editor.apply();

        Intent intent = new Intent(CheonanTerminalUser.this, BusActivity.class);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        finish();
    }
    private final Runnable mHidePart2Runnable = new Runnable() {
        @SuppressLint("InlinedApi")
        @Override
        public void run() {
            // Delayed removal of status and navigation bar
            if (Build.VERSION.SDK_INT >= 30) {
                mContentView.getWindowInsetsController().hide(
                        WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
            } else {
                // Note that some of these constants are new as of API 16 (Jelly Bean)
                // and API 19 (KitKat). It is safe to use them, as they are inlined
                // at compile-time and do nothing on earlier devices.
                mContentView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LOW_PROFILE
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);
            }
        }
    };
    private View mControlsView;
    private final Runnable mShowPart2Runnable = new Runnable() {
        @Override
        public void run() {
            // Delayed display of UI elements
            ActionBar actionBar = getSupportActionBar();
            if (actionBar != null) {
                actionBar.show();
            }
            mControlsView.setVisibility(View.VISIBLE);
        }
    };
    private boolean mVisible;
    private final Runnable mHideRunnable = new Runnable() {
        @Override
        public void run() {
            hide();
        }
    };
    /**
     * Touch listener to use for in-layout UI controls to delay hiding the
     * system UI. This is to prevent the jarring behavior of controls going away
     * while interacting with activity UI.
     */
    private final View.OnTouchListener mDelayHideTouchListener = new View.OnTouchListener() {
        @Override
        public boolean onTouch(View view, MotionEvent motionEvent) {
            switch (motionEvent.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    if (AUTO_HIDE) {
                        delayedHide(AUTO_HIDE_DELAY_MILLIS);
                    }
                    break;
                case MotionEvent.ACTION_UP:
                    view.performClick();
                    break;
                default:
                    break;
            }
            return false;
        }
    };
    private ActivityCheonanTerminalUserBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityCheonanTerminalUserBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mVisible = true;
        mControlsView = binding.fullscreenContentControls;
        mContentView = binding.fullscreenContent;

        // Set up the user interaction to manually show or hide the system UI.
        mContentView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                toggle();
            }
        });

        // Upon interacting with UI controls, delay any scheduled hide()
        // operations to prevent the jarring behavior of controls going away
        // while interacting with the UI.

        FirebaseApp.initializeApp(this);

        // 위치권한 얻어오기
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST_CODE);
        }
    }

    @Override
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.activity_cheonan_terminal_user);

        user17_btn = findViewById(R.id.User17);
        user18_btn = findViewById(R.id.User18);
        user19_btn = findViewById(R.id.User19);
        user20_btn = findViewById(R.id.User20);
        user21_btn = findViewById(R.id.User21);
        user22_btn = findViewById(R.id.User22);
        user23_btn = findViewById(R.id.User23);
        user24_btn = findViewById(R.id.User24);
        logout = findViewById(R.id.LogOut);
        finish = findViewById(R.id.Finish);

        // firestore에서 아산 노선의 user17~24 사용 상태 데이터 읽기
        DocumentReference document = FirebaseFirestore.getInstance().collection("UserBtn").document("User");
        document.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                if(documentSnapshot.exists()){
                    user17=documentSnapshot.getString("user17");
                    user18=documentSnapshot.getString("user18");
                    user19=documentSnapshot.getString("user19");
                    user20=documentSnapshot.getString("user20");
                    user21=documentSnapshot.getString("user21");
                    user22=documentSnapshot.getString("user22");
                    user23=documentSnapshot.getString("user23");
                    user24=documentSnapshot.getString("user24");

                    // 이미 사용중인 user 버튼 비활성화
                    if(user17.equals("yes")) user17_btn.setEnabled(false);
                    if(user18.equals("yes")) user18_btn.setEnabled(false);
                    if(user19.equals("yes")) user19_btn.setEnabled(false);
                    if(user20.equals("yes")) user20_btn.setEnabled(false);
                    if(user21.equals("yes")) user21_btn.setEnabled(false);
                    if(user22.equals("yes")) user22_btn.setEnabled(false);
                    if(user23.equals("yes")) user23_btn.setEnabled(false);
                    if(user24.equals("yes")) user24_btn.setEnabled(false);
                }
            }
        });

        user17_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 이전에 사용한 user버튼 히제
                SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
                if(prefs.contains("user")){
                    String user = prefs.getString("user", "");
                    write_userbtn_data(user, "no");

                    //백그라운드 중지
                    stopLocationService();
                }

                write_userbtn_data("user17", "yes");
                save_user("user17");
            }
        });

        user18_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 이전에 사용한 user버튼 히제
                SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
                if(prefs.contains("user")){
                    String user = prefs.getString("user", "");
                    write_userbtn_data(user, "no");

                    //백그라운드 중지
                    stopLocationService();
                }

                write_userbtn_data("user18", "yes");
                save_user("user18");
            }
        });

        user19_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 이전에 사용한 user버튼 히제
                SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
                if(prefs.contains("user")){
                    String user = prefs.getString("user", "");
                    write_userbtn_data(user, "no");

                    //백그라운드 중지
                    stopLocationService();
                }

                write_userbtn_data("user19", "yes");
                save_user("user19");
            }
        });

        user20_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 이전에 사용한 user버튼 히제
                SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
                if(prefs.contains("user")){
                    String user = prefs.getString("user", "");
                    write_userbtn_data(user, "no");

                    //백그라운드 중지
                    stopLocationService();
                }

                write_userbtn_data("user20", "yes");
                save_user("user20");
            }
        });

        user21_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 이전에 사용한 user버튼 히제
                SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
                if(prefs.contains("user")){
                    String user = prefs.getString("user", "");
                    write_userbtn_data(user, "no");

                    //백그라운드 중지
                    stopLocationService();
                }

                write_userbtn_data("user21", "yes");
                save_user("user21");
            }
        });

        user22_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 이전에 사용한 user버튼 히제
                SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
                if(prefs.contains("user")){
                    String user = prefs.getString("user", "");
                    write_userbtn_data(user, "no");

                    //백그라운드 중지
                    stopLocationService();
                }

                write_userbtn_data("user22", "yes");
                save_user("user22");
            }
        });

        user23_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 이전에 사용한 user버튼 히제
                SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
                if(prefs.contains("user")){
                    String user = prefs.getString("user", "");
                    write_userbtn_data(user, "no");

                    //백그라운드 중지
                    stopLocationService();
                }

                write_userbtn_data("user23", "yes");
                save_user("user23");
            }
        });

        user24_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 이전에 사용한 user버튼 히제
                SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
                if(prefs.contains("user")){
                    String user = prefs.getString("user", "");
                    write_userbtn_data(user, "no");

                    //백그라운드 중지
                    stopLocationService();
                }

                write_userbtn_data("user24", "yes");
                save_user("user24");
            }
        });


        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //자동 로그인 정보 삭제
                SharedPreferences.Editor auto_editor = getSharedPreferences("auto_login", MODE_PRIVATE).edit();
                auto_editor.clear();
                auto_editor.apply();

                // firestore에 현재 user 버튼 사용 상태 업데이트
                SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
                if(prefs.contains("user")){
                    String user = prefs.getString("user", "");
                    write_userbtn_data(user, "no");
                }

                // 선택된 user 정보 삭제
                SharedPreferences.Editor user_editor = getSharedPreferences("CurrentUser", MODE_PRIVATE).edit();
                user_editor.clear();
                user_editor.apply();

                //백그라운드 중지
                stopLocationService();

                //메인화면으로 이동
                Intent intent = new Intent(CheonanTerminalUser.this, MainActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                finish();
            }
        });

        finish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // firestore에 현재 user 버튼 사용 상태 업데이트
                SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
                if(prefs.contains("user")){
                    String user = prefs.getString("user", "");
                    write_userbtn_data(user, "no");
                }

                // 선택된 user 정보 삭제
                SharedPreferences.Editor user_editor = getSharedPreferences("CurrentUser", MODE_PRIVATE).edit();
                user_editor.clear();
                user_editor.apply();

                //백그라운드 중지
                stopLocationService();

                //메인화면으로 이동
                Intent intent = new Intent(CheonanTerminalUser.this, CheonanTerminalUser.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);

            }
        });
    }

    private void toggle() {
        if (mVisible) {
            hide();
        } else {
            show();
        }
    }

    private void hide() {
        // Hide UI first
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        mControlsView.setVisibility(View.GONE);
        mVisible = false;

        // Schedule a runnable to remove the status and navigation bar after a delay
        mHideHandler.removeCallbacks(mShowPart2Runnable);
        mHideHandler.postDelayed(mHidePart2Runnable, UI_ANIMATION_DELAY);
    }

    private void show() {
        // Show the system bar
        if (Build.VERSION.SDK_INT >= 30) {
            mContentView.getWindowInsetsController().show(
                    WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
        } else {
            mContentView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
        }
        mVisible = true;

        // Schedule a runnable to display UI elements after a delay
        mHideHandler.removeCallbacks(mHidePart2Runnable);
        mHideHandler.postDelayed(mShowPart2Runnable, UI_ANIMATION_DELAY);
    }

    /**
     * Schedules a call to hide() in delay milliseconds, canceling any
     * previously scheduled calls.
     */
    private void delayedHide(int delayMillis) {
        mHideHandler.removeCallbacks(mHideRunnable);
        mHideHandler.postDelayed(mHideRunnable, delayMillis);
    }
}