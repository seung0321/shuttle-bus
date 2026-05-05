package com.example.navermap;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.naver.maps.geometry.LatLng;
import com.naver.maps.map.CameraAnimation;
import com.naver.maps.map.CameraUpdate;
import com.naver.maps.map.MapFragment;
import com.naver.maps.map.NaverMap;
import com.naver.maps.map.OnMapReadyCallback;
import com.naver.maps.map.overlay.LocationOverlay;
import com.naver.maps.map.overlay.Marker;
import com.naver.maps.map.overlay.Overlay;
import com.naver.maps.map.overlay.OverlayImage;
import com.naver.maps.map.overlay.PathOverlay;

import java.util.Arrays;

public class Cheonancamline extends AppCompatActivity implements OnMapReadyCallback {

    private NaverMap naverMap;
    private DatabaseReference databaseReference25;
    private DatabaseReference databaseReference26;
    private DatabaseReference databaseReference27;
    private DatabaseReference databaseReference28;
    private DatabaseReference databaseReference29;
    private DatabaseReference databaseReference30;
    private DatabaseReference databaseReference31;
    private DatabaseReference databaseReference32;

    private Marker marker1;
    private Marker marker2;
    private Marker marker3;
    private Marker marker4;
    private Marker marker5;
    private Marker marker6;

    private void MarkOnMap(DatabaseReference databaseReference){
        databaseReference.orderByChild("timestamp").limitToLast(1).addValueEventListener(new ValueEventListener() {
            Marker marker=new Marker();
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Double latitude = snapshot.child("latitude").getValue(Double.class);
                    Double longitude = snapshot.child("longitude").getValue(Double.class);
                    if (latitude != null && longitude != null) {
                        // 이전 마커 삭제
                        if (marker != null) {
                            marker.setMap(null);
                        }
                        // 새로운 마커 추가
                        marker = setMarker(marker, latitude, longitude, R.drawable.location_overlay_icon, 0);
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Log.e("Firebase", "databaseReference 액세스 오류: " + databaseError.getMessage());
            }
        });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cheonanline);

        // Firebase Realtime Database에 접근
        databaseReference25 = FirebaseDatabase.getInstance().getReference("user25");
        databaseReference26 = FirebaseDatabase.getInstance().getReference("user26");
        databaseReference27 = FirebaseDatabase.getInstance().getReference("user27");
        databaseReference28 = FirebaseDatabase.getInstance().getReference("user28");
        databaseReference29 = FirebaseDatabase.getInstance().getReference("user29");
        databaseReference30 = FirebaseDatabase.getInstance().getReference("user30");
        databaseReference31 = FirebaseDatabase.getInstance().getReference("user31");
        databaseReference32 = FirebaseDatabase.getInstance().getReference("user32");


        MapFragment mapFragment = (MapFragment) getSupportFragmentManager().findFragmentById(R.id.MapView);
        if (mapFragment == null) {
            mapFragment = MapFragment.newInstance();
            getSupportFragmentManager().beginTransaction().add(R.id.MapView, mapFragment).commit();
        }
        mapFragment.getMapAsync(this);
    }

    private Marker setMarker(Marker marker,  double lat, double lng, int resourceID, int zIndex)
    {
        if (marker != null) {
            marker.setMap(null);
        }

        marker = new Marker();
        marker.setIcon(OverlayImage.fromResource(resourceID));
        marker.setAlpha(0.8f);
        marker.setPosition(new LatLng(lat, lng));
        marker.setZIndex(zIndex);
        marker.setMap(naverMap);
        marker.setWidth(100);
        marker.setHeight(100);
        marker.setOnClickListener(new Overlay.OnClickListener() {
            @Override
            public boolean onClick(@NonNull Overlay overlay) {
                return true;
            }
        });

        return marker;
    }

    @Override
    public void onMapReady(NaverMap naverMap) {
        this.naverMap = naverMap;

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

        setMarker(marker1, 36.8100512, 127.1434804, R.drawable.baseline_directions_bus_24, 0);
        setMarker(marker2, 36.8004092, 127.1247688, R.drawable.baseline_directions_bus_24, 10);
        setMarker(marker3, 36.8012001, 127.1198189, R.drawable.baseline_directions_bus_24, 0);
        setMarker(marker4, 36.8002696, 127.0712835, R.drawable.baseline_directions_bus_24, 0);
        setMarker(marker5, 36.8012085, 127.1167654, R.drawable.baseline_directions_bus_24, 0);
        setMarker(marker6, 36.7996860, 127.1269361, R.drawable.baseline_directions_bus_24, 0);

        // 초기 위치 설정
        LatLng initialLocation = new LatLng(36.7997761, 127.0748502);
        CameraUpdate cameraUpdate = CameraUpdate.scrollTo(initialLocation);
        naverMap.moveCamera(cameraUpdate);

        // Firebase Realtime Database에서 위치 정보 가져오기
        MarkOnMap(databaseReference25);
        MarkOnMap(databaseReference26);
        MarkOnMap(databaseReference27);
        MarkOnMap(databaseReference28);
        MarkOnMap(databaseReference29);
        MarkOnMap(databaseReference30);
        MarkOnMap(databaseReference31);
        MarkOnMap(databaseReference32);

    }
}