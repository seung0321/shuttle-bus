package com.example.navermap;


import static android.app.PendingIntent.getActivity;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.naver.maps.geometry.LatLng;
import com.naver.maps.map.CameraAnimation;
import com.naver.maps.map.CameraUpdate;
import com.naver.maps.map.MapFragment;
import com.naver.maps.map.NaverMap;
import com.naver.maps.map.OnMapReadyCallback;
import com.naver.maps.map.UiSettings;
import com.naver.maps.map.overlay.LocationOverlay;
import com.naver.maps.map.overlay.Marker;
import com.naver.maps.map.overlay.Overlay;
import com.naver.maps.map.overlay.OverlayImage;
import com.naver.maps.map.overlay.PathOverlay;
import com.naver.maps.map.util.FusedLocationSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Asanline extends AppCompatActivity implements OnMapReadyCallback {

    private NaverMap naverMap;
    private DatabaseReference databaseReference1;
    private DatabaseReference databaseReference2;
    private DatabaseReference databaseReference3;
    private DatabaseReference databaseReference4;
    private DatabaseReference databaseReference5;
    private DatabaseReference databaseReference6;
    private DatabaseReference databaseReference7;
    private DatabaseReference databaseReference8;

    private Marker marker1 = new Marker();
    private Marker marker2 = new Marker();
    private Marker marker3 = new Marker();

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
        setContentView(R.layout.activity_asanline);

        fetchButtonStatusFromFirestore();



        Button btnMark1 = (Button) findViewById(R.id.btnmark1);
        Button btnMark2 = (Button) findViewById(R.id.btnmark2);
        Button btnMark3 = (Button) findViewById(R.id.btnmark3);


        // Firebase Realtime Database에 접근
        databaseReference1 = FirebaseDatabase.getInstance().getReference("user1");
        databaseReference2 = FirebaseDatabase.getInstance().getReference("user2");
        databaseReference3 = FirebaseDatabase.getInstance().getReference("user3");
        databaseReference4 = FirebaseDatabase.getInstance().getReference("user4");
        databaseReference5 = FirebaseDatabase.getInstance().getReference("user5");
        databaseReference6 = FirebaseDatabase.getInstance().getReference("user6");
        databaseReference7 = FirebaseDatabase.getInstance().getReference("user7");
        databaseReference8 = FirebaseDatabase.getInstance().getReference("user8");


        btnMark1.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker1, 36.7944123, 127.1033628, R.drawable.baseline_directions_bus_24, 0);



                Toast.makeText(getApplication(), "아산역", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new LatLng(36.7944123, 127.1033628),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }


        });

        btnMark2.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker2, 36.7979909, 127.1003221, R.drawable.baseline_directions_bus_24, 10);
                Toast.makeText(getApplication(), "펜타포트", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new LatLng(36.7979909, 127.1003221),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });

        btnMark3.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker3, 36.7994320, 127.0718099, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "선문대", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new LatLng(36.7994320, 127.0718099),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });


        MapFragment mapFragment = (MapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.MapView);
        if (mapFragment == null) {
            mapFragment = MapFragment.newInstance();
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.MapView, mapFragment)
                    .commit();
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
                new LatLng   (36.7994301, 127.0718136),
                new LatLng  (36.7979855, 127.0718146),
                new LatLng  (36.7979839, 127.0735698),
                new LatLng (36.7980478, 127.0763998),
                new LatLng   (36.7980569, 127.0779767),
                new LatLng   (36.7976862, 127.0787639),
                new LatLng   (36.7976405, 127.0790056),
                new LatLng   (36.7976770, 127.0794841),
                new LatLng   (36.7977613, 127.0798629),
                new LatLng   (36.7977659, 127.0803005),
                new LatLng   (36.7975530, 127.0818129),
                new LatLng  (36.7975200, 127.0861939),
                new LatLng  (36.7979399, 127.0862271),
                new LatLng   (36.7996522, 127.0860105),
                new LatLng   (36.8002809, 127.0856709),
                new LatLng  (36.8004415, 127.0867897),
                new LatLng   (36.7976448, 127.0872812),
                new LatLng   (36.7955939, 127.0875324),
                new LatLng    (36.7959762, 127.0882844),
                new LatLng   (36.7979216, 127.0920438),
                new LatLng    (36.7987098, 127.0936203),
                new LatLng    (36.7993241, 127.0951783),
                new LatLng   (36.8000114, 127.0978696),
                new LatLng   (36.8002098, 127.0993616),
                new LatLng   (36.8000643, 127.0996630),
                new LatLng   (36.7988363, 127.1000093),
                new LatLng   (36.7979909, 127.1003221),
                new LatLng   (36.7963027, 127.1007225),
                new LatLng   (36.7954674, 127.1008908),
                new LatLng   (36.7934482, 127.1014175),
                new LatLng   (36.7919172, 127.1018590),
                new LatLng  (36.7919674, 127.1021095),
                new LatLng   (36.7923670, 127.1021236),
                new LatLng   (36.7928229, 127.1036742),
                new LatLng    (36.7931888, 127.1037044),
                new LatLng  (36.7944123, 127.1033628)
        ));
        path.setMap(naverMap);

        // Firebase Realtime Database에서 위치 정보 가져오기
        MarkOnMap(databaseReference1);
        MarkOnMap(databaseReference2);
        MarkOnMap(databaseReference3);
        MarkOnMap(databaseReference4);
        MarkOnMap(databaseReference5);
        MarkOnMap(databaseReference6);
        MarkOnMap(databaseReference7);
        MarkOnMap(databaseReference8);



        // 초기 위치 설정
        LatLng initialLocation = new LatLng(36.7997761, 127.0748502);
        CameraUpdate cameraUpdate = CameraUpdate.scrollTo(initialLocation);
        naverMap.moveCamera(cameraUpdate);
    }
    private void fetchButtonStatusFromFirestore() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference docRef = db.collection("button_status").document("status_doc");
        docRef.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                if (documentSnapshot.exists()) {
                    String buttonStatus = documentSnapshot.getString("buttonStatus");
                    if (buttonStatus != null) {
                        // 만차 상태인 경우 full_bus 아이콘으로 변경
                        if (buttonStatus.equals("full")) {
                            changeMarkerIcon(R.drawable.full_bus);
                        } else {
                            // 만차가 아닌 경우 기본 아이콘으로 변경
                            changeMarkerIcon(R.drawable.location_overlay_icon);
                        }
                    }
                }
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Log.e("Firestore", "버튼 상태 가져오기 실패", e);
            }
        });
    }

    private void handleButtonStatusChange(String buttonStatus) {
        // 버튼 상태에 따라 마커의 아이콘을 변경합니다.
        Log.d("Firestore", "버튼 상태 변경: " + buttonStatus);
        if (buttonStatus.equals("full")) {
            // 만차 상태인 경우 full_bus 아이콘으로 변경
            changeMarkerIcon(R.drawable.full_bus);
        } else {
            // 만차가 아닌 경우 기본 아이콘으로 변경
            changeMarkerIcon(R.drawable.location_overlay_icon);
        }
    }



        public void changeMarkerIcon ( int newIconResourceId){
            // 모든 마커에 대해 아이콘을 변경합니다.
            marker1.setIcon(OverlayImage.fromResource(newIconResourceId));
            marker2.setIcon(OverlayImage.fromResource(newIconResourceId));
            marker3.setIcon(OverlayImage.fromResource(newIconResourceId));
        }


}