package com.example.navermap;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.PointF;
import android.location.Location;
import android.os.Bundle;
import android.view.Gravity;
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
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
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
import com.naver.maps.map.util.FusedLocationSource;

import java.util.ArrayList;
import java.util.List;


public class BusActivity extends AppCompatActivity implements NaverMap.OnMapClickListener,
        OnMapReadyCallback {


    private DatabaseReference databaseReference;
    private Location lastLocation;

    private GeofencingClient geofencingClient;
    private List<Geofence> geofenceList = new ArrayList<>();

    private Marker marker1 = new Marker();
    private Marker marker2 = new Marker();
    private Marker marker3 = new Marker();

    private Marker marker4 = new Marker();
    private Marker marker5 = new Marker();
    private Marker marker6 = new Marker();

    // Firebase 데이터베이스 인스턴스 가져오기

    private FusedLocationProviderClient fusedLocationClient;
    private NaverMap naverMap;
    private FusedLocationSource locationSource;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1000;
    private static final String[] PERMISSIONS = {
            android.Manifest.permission.ACCESS_FINE_LOCATION,
            android.Manifest.permission.ACCESS_COARSE_LOCATION


    };
    List<LatLng> lstLatLng = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bus_main);
//지오펜스
        geofencingClient = LocationServices.getGeofencingClient(this);

        Intent it = new Intent(this,MyService.class);
        startService(it);

        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference("user_location");



        Button btnMark1 = (Button) findViewById(R.id.btnmark1);
        Button btnMark2 = (Button) findViewById(R.id.btnmark2);
        Button btnMark3 = (Button) findViewById(R.id.btnmark3);
        Button btnMark4 = (Button) findViewById(R.id.btnmark4);
        Button btnMark5 = (Button) findViewById(R.id.btnmark5);
        Button btnMark6 = (Button) findViewById(R.id.btnmark6);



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
        requestLocationUpdates();
    }



    private void requestLocationUpdates() {
        LocationRequest locationRequest = LocationRequest.create()
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY)
                .setInterval(5000) // 위치 업데이트 간격 (5초)
                .setFastestInterval(3000); // 최소 업데이트 간격 (3초)

        // 위치 정보 권한 확인
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST_CODE);
            return;
        }

        // 위치 업데이트 요청
        fusedLocationClient.requestLocationUpdates(locationRequest, new LocationCallback() {
            @Override
            public void onLocationResult(@NonNull LocationResult locationResult) {
                super.onLocationResult(locationResult);
                if (locationResult.getLastLocation() != null) {
                    Location location = locationResult.getLastLocation();
                    updateLocation(location.getLatitude(), location.getLongitude());
                }
            }
        }, null);
    }

    private void updateLocation(double latitude, double longitude) {
        // 사용자의 위치 정보를 Firebase에 업데이트
        String userID = databaseReference.push().getKey();
        if (userID != null) {
            databaseReference.child(userID).child("latitude").setValue(latitude);
            databaseReference.child(userID).child("longitude").setValue(longitude);

        }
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





    @Override
    public void onMapClick(@NonNull PointF pointF, @NonNull LatLng latLng) {

    }

}
