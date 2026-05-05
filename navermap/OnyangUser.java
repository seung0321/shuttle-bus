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

import com.example.navermap.databinding.ActivityOnyangUserBinding;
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
public class OnyangUser extends AppCompatActivity {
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
    String user33, user34, user35, user36, user37, user38, user39, user40;
    Button user33_btn, user34_btn, user35_btn, user36_btn, user37_btn, user38_btn, user39_btn, user40_btn;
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
        SharedPreferences.Editor onyang_editor = getSharedPreferences("CurrentUser", MODE_PRIVATE).edit();

        // 새로 선택된 user 정보 저장
        onyang_editor.putString("user", user);
        onyang_editor.apply();

        Intent intent = new Intent(OnyangUser.this, BusActivity.class);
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
    private ActivityOnyangUserBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityOnyangUserBinding.inflate(getLayoutInflater());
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
        setContentView(R.layout.activity_onyang_user);

        user33_btn = findViewById(R.id.User33);
        user34_btn = findViewById(R.id.User34);
        user35_btn = findViewById(R.id.User35);
        user36_btn = findViewById(R.id.User36);
        user37_btn = findViewById(R.id.User37);
        user38_btn = findViewById(R.id.User38);
        user39_btn = findViewById(R.id.User39);
        user40_btn = findViewById(R.id.User40);
        logout = findViewById(R.id.LogOut);
        finish = findViewById(R.id.Finish);

        // firestore에서 아산 노선의 user33~40 사용 상태 데이터 읽기
        DocumentReference document = FirebaseFirestore.getInstance().collection("UserBtn").document("User");
        document.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                if(documentSnapshot.exists()){
                    user33=documentSnapshot.getString("user33");
                    user34=documentSnapshot.getString("user34");
                    user35=documentSnapshot.getString("user35");
                    user36=documentSnapshot.getString("user36");
                    user37=documentSnapshot.getString("user37");
                    user38=documentSnapshot.getString("user38");
                    user39=documentSnapshot.getString("user39");
                    user40=documentSnapshot.getString("user40");

                    // 이미 사용중인 user 버튼 비활성화
                    if(user33.equals("yes")) user33_btn.setEnabled(false);
                    if(user34.equals("yes")) user34_btn.setEnabled(false);
                    if(user35.equals("yes")) user35_btn.setEnabled(false);
                    if(user36.equals("yes")) user36_btn.setEnabled(false);
                    if(user37.equals("yes")) user37_btn.setEnabled(false);
                    if(user38.equals("yes")) user38_btn.setEnabled(false);
                    if(user39.equals("yes")) user39_btn.setEnabled(false);
                    if(user40.equals("yes")) user40_btn.setEnabled(false);
                }
            }
        });

        user33_btn.setOnClickListener(new View.OnClickListener() {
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

                write_userbtn_data("user33", "yes");
                save_user("user33");
            }
        });

        user34_btn.setOnClickListener(new View.OnClickListener() {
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

                write_userbtn_data("user34", "yes");
                save_user("user34");
            }
        });

        user35_btn.setOnClickListener(new View.OnClickListener() {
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

                write_userbtn_data("user35", "yes");
                save_user("user35");
            }
        });

        user36_btn.setOnClickListener(new View.OnClickListener() {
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

                write_userbtn_data("user36", "yes");
                save_user("user36");
            }
        });

        user37_btn.setOnClickListener(new View.OnClickListener() {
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

                write_userbtn_data("user37", "yes");
                save_user("user37");
            }
        });

        user38_btn.setOnClickListener(new View.OnClickListener() {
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

                write_userbtn_data("user38", "yes");
                save_user("user38");
            }
        });

        user39_btn.setOnClickListener(new View.OnClickListener() {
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

                write_userbtn_data("user39", "yes");
                save_user("user39");
            }
        });

        user40_btn.setOnClickListener(new View.OnClickListener() {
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

                write_userbtn_data("user40", "yes");
                save_user("user40");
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
                Intent intent = new Intent(OnyangUser.this, MainActivity.class);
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
                Intent intent = new Intent(OnyangUser.this, OnyangUser.class);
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