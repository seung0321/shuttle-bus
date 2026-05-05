package com.example.navermap;

import android.content.Intent;
import android.content.pm.PackageManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;

import android.Manifest;
import android.graphics.Color;
import android.graphics.PointF;
import android.location.Location;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import com.google.common.net.InternetDomainName;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.naver.maps.geometry.LatLng;
import com.naver.maps.map.CameraAnimation;
import com.naver.maps.map.CameraUpdate;
import com.naver.maps.map.LocationSource;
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
import java.util.List;


public class MainActivity extends AppCompatActivity implements NaverMap.OnMapClickListener,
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
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION


    };
    List<LatLng> lstLatLng = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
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
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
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




        PathOverlay path = new PathOverlay();
        path.setColor(Color.GREEN);

        path.setPatternInterval(10);
        path.setCoords(Arrays.asList(
                new LatLng(36.8001821, 127.0708896),
                new LatLng(36.7994256, 127.0718237),
                new LatLng(36.7979850, 127.0718099),
                new LatLng(36.7980679, 127.0779733),
                new LatLng(36.7976314, 127.0789996),
                new LatLng(36.7977597, 127.0798783),
                new LatLng(36.7975516, 127.0818313),
                new LatLng(36.7974963, 127.0862047),
                new LatLng(36.7989697, 127.0861037),
                new LatLng(36.8002702, 127.0857235),
                new LatLng(36.8004006, 127.0867807),
                new LatLng(36.7956667, 127.0875669),
                new LatLng(36.7987378, 127.0936243),
                new LatLng(36.7993872, 127.0952571),
                new LatLng(36.8003198, 127.0996948),
                new LatLng(36.8015191, 127.1054784),
                new LatLng(36.8018028, 127.1075014),
                new LatLng(36.8019215, 127.1087872),
                new LatLng(36.8018890, 127.1119810),
                new LatLng(36.8010860, 127.1185135),
                new LatLng(36.7998379, 127.1264123),
                new LatLng(36.7995442, 127.1275834),
                new LatLng(36.7992425, 127.1283532),
                new LatLng(36.7978913, 127.1304356),
                new LatLng(36.7990895, 127.1311541),
                new LatLng(36.7998122, 127.1331024),
                new LatLng(36.8003056, 127.1346554),
                new LatLng(36.8007754, 127.1357675),
                new LatLng(36.8017094, 127.1376001),
                new LatLng(36.8023501, 127.1395626),
                new LatLng(36.8028297, 127.1429019),
                new LatLng(36.8029787, 127.1434309),
                new LatLng(36.8043228, 127.1434966),
                new LatLng(36.8059842, 127.1431643),
                new LatLng(36.8066492, 127.1431936),
                new LatLng(36.8089790, 127.1431386),
                new LatLng(36.8093972, 127.1433424),
                new LatLng(36.8099657, 127.1439379),
                new LatLng(36.8100368, 127.1435352)
        ));
        path.setMap(naverMap);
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