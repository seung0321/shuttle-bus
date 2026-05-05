package com.example.navermap;

import android.Manifest;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.PointF;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentManager;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.naver.maps.geometry.LatLng;
import com.naver.maps.map.CameraAnimation;
import com.naver.maps.map.CameraUpdate;
import com.naver.maps.map.LocationTrackingMode;
import com.naver.maps.map.MapFragment;
import com.naver.maps.map.NaverMap;
import com.naver.maps.map.OnMapReadyCallback;
import com.naver.maps.map.UiSettings;
import com.naver.maps.map.overlay.LocationOverlay;
import com.naver.maps.map.overlay.Marker;
import com.naver.maps.map.overlay.OverlayImage;
import com.naver.maps.map.overlay.PathOverlay;
import com.naver.maps.map.util.FusedLocationSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class BusActivity extends AppCompatActivity implements NaverMap.OnMapClickListener, OnMapReadyCallback {

    private Location lastLocation;

    private GeofencingClient geofencingClient;
    private List<Geofence> geofenceList = new ArrayList<>();

    private Marker marker1 = new Marker();
    private Marker marker2 = new Marker();
    private Marker marker3 = new Marker();

    private Marker marker4 = new Marker();
    private Marker marker5 = new Marker();
    private Marker marker6 = new Marker();
    Button  buttontest;

    // Firebase 데이터베이스 인스턴스 가져오기

    private FusedLocationProviderClient fusedLocationClient;
    private NaverMap naverMap;
    private FusedLocationSource locationSource;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1000;
    private static final int BACKGROUND_LOCATION_PERMISSION_REQUEST_CODE = 1001;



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

    private void startLocationService() {

        String user="";

        // Preferences에서 name 값을 불러와 사용
        SharedPreferences prefs = getSharedPreferences("CurrentUser", MODE_PRIVATE);
        if(prefs.contains("user")){
            user = prefs.getString("user", "");

            Log.e("user", "user : "+user);
        }
        else{
            Log.e("user", "user 존재x!!");
        }

        if (!isLocationServiceRunning()) {
            Intent intent = new Intent(this, MyService.class);
            intent.setAction(user);
            startForegroundService(intent);
            Toast.makeText(this, "위치 권한 기능을 설정하였습니다.", Toast.LENGTH_SHORT).show();
        }
    }

    private static final String[] PERMISSIONS = {
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION


    };
    List<LatLng> lstLatLng = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bus_main);

        //위치권한 항상허용 얻어오기
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q){
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_BACKGROUND_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_BACKGROUND_LOCATION},
                        BACKGROUND_LOCATION_PERMISSION_REQUEST_CODE);
            }
        }

        //지오펜스
        geofencingClient = LocationServices.getGeofencingClient(this);


        Button btnMark1 = (Button) findViewById(R.id.btnmark1);
        Button btnMark2 = (Button) findViewById(R.id.btnmark2);
        Button btnMark3 = (Button) findViewById(R.id.btnmark3);
        Button btnMark4 = (Button) findViewById(R.id.btnmark4);
        Button btnMark5 = (Button) findViewById(R.id.btnmark5);
        Button btnMark6 = (Button) findViewById(R.id.btnmark6);

        Button buttontest = findViewById(R.id.buttontest);


        buttontest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(com.example.navermap.BusActivity.this, AdminActivity.class);
                startActivity(intent);

            }
        });
        Button full = findViewById(R.id.full);

// Firestore에서 버튼 상태를 가져와서 버튼 초기 텍스트 설정
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference docRef = db.collection("button_status").document("status_doc");
        docRef.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                if (documentSnapshot.exists()) {
                    String buttonStatus = documentSnapshot.getString("buttonStatus");
                    if (buttonStatus != null && buttonStatus.equals("full")) {
                        // Firestore의 버튼 상태가 "full"이면 버튼 텍스트를 "만차 취소"로 설정
                        full.setText("만차 취소");
                    } else {
                        // 그렇지 않으면 버튼 텍스트를 "만차"로 설정
                        full.setText("만차");
                    }
                } else {
                    // 문서가 존재하지 않으면 기본 텍스트인 "만차"로 설정
                    full.setText("만차");
                }
            }
        });

        full.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Firestore에 버튼 상태 업데이트
                updateFirestoreButtonStatus();

                // 아이콘 변경 코드 추가
                LocationOverlay locationOverlay = naverMap.getLocationOverlay();
                // 현재 아이콘이 full_bus이면 location_overlay_icon으로 변경, 아니면 full_bus로 변경
                if (locationOverlay.getIcon().equals(OverlayImage.fromResource(R.drawable.location_overlay_icon))) {
                    locationOverlay.setIcon(OverlayImage.fromResource(R.drawable.full_bus));
                    // 버튼 텍스트를 "만차 취소"로 변경
                    full.setText("만차 취소");
                } else {
                    locationOverlay.setIcon(OverlayImage.fromResource(R.drawable.location_overlay_icon));
                    // 버튼 텍스트를 "만차"로 변경
                    full.setText("만차");
                }
            }
        });







        btnMark1.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker1, 36.8100512, 127.1434804, R.drawable.baseline_directions_bus_24, 0);



                Toast.makeText(getApplication(), "천안역", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new LatLng(36.8100512, 127.1434804),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }


        });

        btnMark2.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker2, 36.8004092, 127.1247688, R.drawable.baseline_directions_bus_24, 10);
                Toast.makeText(getApplication(), "하이렉스파 건너편", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new LatLng(36.8004092, 127.1247688),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });

        btnMark3.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker3, 36.8012001, 127.1198189, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "용암마을", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new LatLng(36.8012001, 127.1198189),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });
        btnMark4.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker4, 36.8002696, 127.0712835, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "선문대(아산)", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new LatLng(36.8002696, 127.0712835),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });
        btnMark5.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker5, 36.8012085, 127.1167654, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "월봉청솔1단지", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new LatLng(36.8012085, 127.1167654),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });
        btnMark6.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker6, 36.7996860, 127.1269361, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "하이마트", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new LatLng(36.7996860, 127.1269361),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        FragmentManager fm = getSupportFragmentManager();
        MapFragment mapFragment = (MapFragment) fm.findFragmentById(R.id.map);
        if (mapFragment == null) {
            fm.beginTransaction().add(R.id.map, mapFragment).commit();
        }
        mapFragment.getMapAsync(this);
        locationSource = new FusedLocationSource(this, LOCATION_PERMISSION_REQUEST_CODE);

        // 백그라운드 실행
        startLocationService();
    }

    private void setMarker(Marker marker,  double lat, double lng, int resourceID, int zIndex)
    {
        //원근감 표시
        marker.setIconPerspectiveEnabled(true);
        //아이콘 지정
        marker.setIcon(OverlayImage.fromResource(resourceID));
        //마커의 투명도
        marker.setAlpha(0.8f);
        //마커 위치
        marker.setPosition(new LatLng(lat, lng));
        //마커 우선순위
        marker.setZIndex(zIndex);
        //마커 표시
        marker.setMap(naverMap);
    }




    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {

        if (locationSource.onRequestPermissionsResult(requestCode, permissions, grantResults)) {
            if (!locationSource.isActivated()) {
                naverMap.setLocationTrackingMode(LocationTrackingMode.None);
                return;
            } else {
                naverMap.setLocationTrackingMode(LocationTrackingMode.Follow);
            }

        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

    }

    public void onClick(View v) {
        // 만차 버튼을 누를 때 Firestore에 버튼 상태 업데이트
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference docRef = db.collection("button_status").document("status_doc");
        Map<String, Object> updates = new HashMap<>();
        updates.put("buttonStatus", "full");
        docRef.set(updates)
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        Log.d("Firestore", "버튼 상태 업데이트: 만차");
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.e("Firestore", "버튼 상태 업데이트 실패", e);
                    }
                });
    }

    // 뒤로가기 버튼 클릭시
    @Override
    public boolean onKeyDown(int keycode, KeyEvent event){
        if(keycode==KeyEvent.KEYCODE_BACK){
            Intent intent = new Intent(BusActivity.this, BusRoute.class);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);

            return true;
        }

        return false;
    }

    @Override
    public void onMapClick(@NonNull PointF pointF, @NonNull LatLng latLng) {

    }

    @Override
    public void onMapReady(@NonNull NaverMap naverMap) {

        this.naverMap = naverMap;
        naverMap.setLocationSource(locationSource);  //현재위치 표시
        ActivityCompat.requestPermissions(this, PERMISSIONS, LOCATION_PERMISSION_REQUEST_CODE);

        UiSettings uiSettings = naverMap.getUiSettings();
        uiSettings.setCompassEnabled(false); // 기본값 : true
        uiSettings.setScaleBarEnabled(true); // 기본값 : true
        uiSettings.setZoomControlEnabled(true); // 기본값 : true
        uiSettings.setLocationButtonEnabled(true); // 기본값 : false
        uiSettings.setLogoGravity(Gravity.RIGHT|Gravity.BOTTOM);

        LocationOverlay locationOverlay = naverMap.getLocationOverlay();
        locationOverlay.setVisible(true);

        locationOverlay.setIcon(OverlayImage.fromResource(R.drawable.location_overlay_icon));
        locationOverlay.setIconWidth(100);
        locationOverlay.setIconHeight(100);

    }

    // Firestore에 버튼 상태 업데이트
    private void updateFirestoreButtonStatus() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference docRef = db.collection("button_status").document("status_doc");
        docRef.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                if (documentSnapshot.exists()) {
                    String buttonStatus = documentSnapshot.getString("buttonStatus");
                    if (buttonStatus != null && buttonStatus.equals("full")) {
                        // Firestore의 버튼 상태가 "full"이면 "not full"로 변경
                        docRef.update("buttonStatus", "not full");
                    } else {
                        // 그렇지 않으면 "full"로 변경
                        docRef.update("buttonStatus", "full");
                    }
                }
            }
        });
    }

}