package com.example.navermap;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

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


public class Onyangline extends AppCompatActivity implements OnMapReadyCallback {

    private NaverMap naverMap;
    private DatabaseReference databaseReference33;
    private DatabaseReference databaseReference34;
    private DatabaseReference databaseReference35;
    private DatabaseReference databaseReference36;
    private DatabaseReference databaseReference37;
    private DatabaseReference databaseReference38;
    private DatabaseReference databaseReference39;
    private DatabaseReference databaseReference40;

    private Marker marker1 = new Marker();
    private Marker marker2 = new Marker();
    private Marker marker3 = new Marker();

    private Marker marker4 = new Marker();
    private Marker marker5 = new Marker();
    private Marker marker6 = new Marker();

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
        setContentView(R.layout.activity_onyangline);


        Button btnMark1 = (Button) findViewById(R.id.btnmark1);
        Button btnMark2 = (Button) findViewById(R.id.btnmark2);
        Button btnMark3 = (Button) findViewById(R.id.btnmark3);
        Button btnMark4 = (Button) findViewById(R.id.btnmark4);
        Button btnMark5 = (Button) findViewById(R.id.btnmark5);
        Button btnMark6 = (Button) findViewById(R.id.btnmark6);

        // Firebase Realtime Database에 접근
        databaseReference33 = FirebaseDatabase.getInstance().getReference("user33");
        databaseReference34 = FirebaseDatabase.getInstance().getReference("user34");
        databaseReference35 = FirebaseDatabase.getInstance().getReference("user35");
        databaseReference36 = FirebaseDatabase.getInstance().getReference("user36");
        databaseReference37 = FirebaseDatabase.getInstance().getReference("user37");
        databaseReference38 = FirebaseDatabase.getInstance().getReference("user38");
        databaseReference39 = FirebaseDatabase.getInstance().getReference("user39");
        databaseReference40 = FirebaseDatabase.getInstance().getReference("user40");

        btnMark1.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker1, 36.80031, 127.0712, R.drawable.baseline_directions_bus_24, 0);



                Toast.makeText(getApplication(), "선문대", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.80031, 127.0712),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }


        });

        btnMark2.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker2, 36.7748324, 127.0158500, R.drawable.baseline_directions_bus_24, 10);
                Toast.makeText(getApplication(), "주은아파트", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.7748324, 127.0158500),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });

        btnMark3.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker3, 36.7843053, 127.0052234, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "온양온천역 김병모내과앞", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.7843053, 127.0052234),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });
        btnMark4.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker4, 36.7844867, 127.0140666, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "아산동양고속터미널", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.7844867, 127.0140666),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });
        btnMark5.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker5, 36.7899623, 127.0124774, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "권곡초등학교", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.7899623, 127.0124774),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });
        btnMark6.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker6, 36.7999051, 127.0711752, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "선문대정류소", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.7999051, 127.0711752),15)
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


        PathOverlay greenPath = new PathOverlay();
        greenPath.setColor(Color.GREEN);
        greenPath.setPatternInterval(10);
        greenPath.setCoords(Arrays.asList(
                new com.naver.maps.geometry.LatLng(36.80031, 127.0712),
                new com.naver.maps.geometry.LatLng(36.7997534, 127.0713814),
                new com.naver.maps.geometry.LatLng(36.7994755, 127.0717398),
                new com.naver.maps.geometry.LatLng(36.7990787, 127.0717647),
                new com.naver.maps.geometry.LatLng(36.7979820, 127.0717921),
                new com.naver.maps.geometry.LatLng(36.7979922, 127.0734917),
                new com.naver.maps.geometry.LatLng(36.7979713, 127.0763730),
                new com.naver.maps.geometry.LatLng(36.7979621, 127.0780008),
                new com.naver.maps.geometry.LatLng(36.7978929, 127.0781855),
                new com.naver.maps.geometry.LatLng(36.7976099, 127.0787987),
                new com.naver.maps.geometry.LatLng(36.7975712, 127.0790670),
                new com.naver.maps.geometry.LatLng(36.7976596, 127.0803152),
                new com.naver.maps.geometry.LatLng(36.7975503, 127.0814189),
                new com.naver.maps.geometry.LatLng(36.7975538, 127.0818233),
                new com.naver.maps.geometry.LatLng(36.7975439, 127.0829944),
                new com.naver.maps.geometry.LatLng(36.7975227, 127.0845051),
                new com.naver.maps.geometry.LatLng(36.7975065, 127.0861731),
                new com.naver.maps.geometry.LatLng(36.7978094, 127.0862261),
                new com.naver.maps.geometry.LatLng(36.7981109, 127.0862120),
                new com.naver.maps.geometry.LatLng(36.7987767, 127.0861262),
                new com.naver.maps.geometry.LatLng(36.7995877, 127.0860236),
                new com.naver.maps.geometry.LatLng(36.7998489, 127.0859344),
                new com.naver.maps.geometry.LatLng(36.8002874, 127.0856763),
                new com.naver.maps.geometry.LatLng(36.8003115, 127.0862898),
                new com.naver.maps.geometry.LatLng(36.8004006, 127.0867807),
                new com.naver.maps.geometry.LatLng(36.7997072, 127.0868849),
                new com.naver.maps.geometry.LatLng(36.7990594, 127.0870110),
                new com.naver.maps.geometry.LatLng(36.7982403, 127.0871679),
                new com.naver.maps.geometry.LatLng(36.7979356, 127.0872293),
                new com.naver.maps.geometry.LatLng(36.7977815, 127.0872568),
                new com.naver.maps.geometry.LatLng(36.7975312, 127.0872698),
                new com.naver.maps.geometry.LatLng(36.7969897, 127.0872993),
                new com.naver.maps.geometry.LatLng(36.7957773, 127.0875049),
                new com.naver.maps.geometry.LatLng(36.7951568, 127.0875702),
                new com.naver.maps.geometry.LatLng(36.7947404, 127.0875853),
                new com.naver.maps.geometry.LatLng(36.7938036, 127.0876661),
                new com.naver.maps.geometry.LatLng(36.7922099, 127.0878163),
                new com.naver.maps.geometry.LatLng(36.7914766, 127.0878847),
                new com.naver.maps.geometry.LatLng(36.7904754, 127.0879924),
                new com.naver.maps.geometry.LatLng(36.7897290, 127.0881302),
                new com.naver.maps.geometry.LatLng(36.7889511, 127.0883491),
                new com.naver.maps.geometry.LatLng(36.7883521, 127.0885231),
                new com.naver.maps.geometry.LatLng(36.7874512, 127.0889385),
                new com.naver.maps.geometry.LatLng(36.7858160, 127.0899128),
                new com.naver.maps.geometry.LatLng(36.7851130, 127.0903252),
                new com.naver.maps.geometry.LatLng(36.7842865, 127.0908338),
                new com.naver.maps.geometry.LatLng(36.7831799, 127.0915054),
                new com.naver.maps.geometry.LatLng(36.7821982, 127.0921692),
                new com.naver.maps.geometry.LatLng(36.7819807, 127.0921810),
                new com.naver.maps.geometry.LatLng(36.7818048, 127.0921190),
                new com.naver.maps.geometry.LatLng(36.7807183, 127.0893546),
                new com.naver.maps.geometry.LatLng(36.7801895, 127.0882649),
                new com.naver.maps.geometry.LatLng(36.7787889, 127.0842228),
                new com.naver.maps.geometry.LatLng(36.7780772, 127.0821492),
                new com.naver.maps.geometry.LatLng(36.7773339, 127.0800775),
                new com.naver.maps.geometry.LatLng(36.7770433, 127.0787511),
                new com.naver.maps.geometry.LatLng(36.7769601, 127.0779783),
                new com.naver.maps.geometry.LatLng(36.7769246, 127.0772887),
                new com.naver.maps.geometry.LatLng(36.7769357, 127.0765990),
                new com.naver.maps.geometry.LatLng(36.7770111, 127.0758118),
                new com.naver.maps.geometry.LatLng(36.7771035, 127.0751178),
                new com.naver.maps.geometry.LatLng(36.7774821, 127.0734384),
                new com.naver.maps.geometry.LatLng(36.7779357, 127.0717935),
                new com.naver.maps.geometry.LatLng(36.7790850, 127.0674637),
                new com.naver.maps.geometry.LatLng(36.7792755, 127.0666785),
                new com.naver.maps.geometry.LatLng(36.7793646, 127.0660023),
                new com.naver.maps.geometry.LatLng(36.7793990, 127.0649213),
                new com.naver.maps.geometry.LatLng(36.7793598, 127.0642960),
                new com.naver.maps.geometry.LatLng(36.7792005, 127.0633714),
                new com.naver.maps.geometry.LatLng(36.7788262, 127.0617758),
                new com.naver.maps.geometry.LatLng(36.7785477, 127.0606771),
                new com.naver.maps.geometry.LatLng(36.7781328, 127.0588183),
                new com.naver.maps.geometry.LatLng(36.7775861, 127.0567289),
                new com.naver.maps.geometry.LatLng(36.7734727, 127.0435150),
                new com.naver.maps.geometry.LatLng(36.7730183, 127.0426245),
                new com.naver.maps.geometry.LatLng(36.7727328, 127.0417102),
                new com.naver.maps.geometry.LatLng(36.7726740, 127.0411177),
                new com.naver.maps.geometry.LatLng(36.7726796, 127.0403550),
                new com.naver.maps.geometry.LatLng(36.7727865, 127.0398796),
                new com.naver.maps.geometry.LatLng(36.7730091, 127.0389840),
                new com.naver.maps.geometry.LatLng(36.7734885, 127.0369777),
                new com.naver.maps.geometry.LatLng(36.7738709, 127.0353530),
                new com.naver.maps.geometry.LatLng(36.7743506, 127.0333494),
                new com.naver.maps.geometry.LatLng(36.7745482, 127.0329360),
                new com.naver.maps.geometry.LatLng(36.7748440, 127.0318432),
                new com.naver.maps.geometry.LatLng(36.7748904, 127.0315255),
                new com.naver.maps.geometry.LatLng(36.7749325, 127.0310732),
                new com.naver.maps.geometry.LatLng(36.7757516, 127.0277815),
                new com.naver.maps.geometry.LatLng(36.7766292, 127.0242691),
                new com.naver.maps.geometry.LatLng(36.7769869, 127.0228931),
                new com.naver.maps.geometry.LatLng(36.7772082, 127.0221659),
                new com.naver.maps.geometry.LatLng(36.7774013, 127.0216244),
                new com.naver.maps.geometry.LatLng(36.7776148, 127.0211343),
                new com.naver.maps.geometry.LatLng(36.7779338, 127.0204899),
                new com.naver.maps.geometry.LatLng(36.7784752, 127.0194096),
                new com.naver.maps.geometry.LatLng(36.7782000, 127.0192765),
                new com.naver.maps.geometry.LatLng(36.7769896, 127.0185429),
                new com.naver.maps.geometry.LatLng(36.7764504, 127.0182177),
                new com.naver.maps.geometry.LatLng(36.7751976, 127.0174610),
                new com.naver.maps.geometry.LatLng(36.7749339, 127.0171475),
                new com.naver.maps.geometry.LatLng(36.7748458, 127.0168089),
                new com.naver.maps.geometry.LatLng(36.7748359, 127.0161286),
                new com.naver.maps.geometry.LatLng(36.7748324, 127.0158500),
                new com.naver.maps.geometry.LatLng(36.7747975, 127.0146775),
                new com.naver.maps.geometry.LatLng(36.7748039, 127.0132905),
                new com.naver.maps.geometry.LatLng(36.7748101, 127.0129636),
                new com.naver.maps.geometry.LatLng(36.7750142, 127.0126085),
                new com.naver.maps.geometry.LatLng(36.7757395, 127.0120781),
                new com.naver.maps.geometry.LatLng(36.7772633, 127.0109576),
                new com.naver.maps.geometry.LatLng(36.7780504, 127.0104266),
                new com.naver.maps.geometry.LatLng(36.7786114, 127.0100155),
                new com.naver.maps.geometry.LatLng(36.7789272, 127.0098656),
                new com.naver.maps.geometry.LatLng(36.7791221, 127.0098643),
                new com.naver.maps.geometry.LatLng(36.7793920, 127.0099273),
                new com.naver.maps.geometry.LatLng(36.7796686, 127.0099823),
                new com.naver.maps.geometry.LatLng(36.7801520, 127.0101248),
                new com.naver.maps.geometry.LatLng(36.7803507, 127.0090251),
                new com.naver.maps.geometry.LatLng(36.7805567, 127.0079683),
                new com.naver.maps.geometry.LatLng(36.7807860, 127.0068616),
                new com.naver.maps.geometry.LatLng(36.7810277, 127.0055446),
                new com.naver.maps.geometry.LatLng(36.7812164, 127.0045894),
                new com.naver.maps.geometry.LatLng(36.7813241, 127.0040965),
                new com.naver.maps.geometry.LatLng(36.7819662, 127.0043229),
                new com.naver.maps.geometry.LatLng(36.7828418, 127.0046461),
                new com.naver.maps.geometry.LatLng(36.7835346, 127.0049270),
                new com.naver.maps.geometry.LatLng(36.7838969, 127.0050467),
                new com.naver.maps.geometry.LatLng(36.7843053, 127.0052234),
                new com.naver.maps.geometry.LatLng(36.7850899, 127.0055034),
                new com.naver.maps.geometry.LatLng(36.7860560, 127.0058065),
                new com.naver.maps.geometry.LatLng(36.7858665, 127.0068143),
                new com.naver.maps.geometry.LatLng(36.7855477, 127.0083951),
                new com.naver.maps.geometry.LatLng(36.7851350, 127.0105855),
                new com.naver.maps.geometry.LatLng(36.7849600, 127.0115491),
                new com.naver.maps.geometry.LatLng(36.7848034, 127.0123655),
                new com.naver.maps.geometry.LatLng(36.7845752, 127.0135460),
                new com.naver.maps.geometry.LatLng(36.7844867, 127.0140666)
        ));
        greenPath.setMap(naverMap);
        PathOverlay bluePath = new PathOverlay();
        bluePath.setColor(Color.BLUE);
        bluePath.setPatternInterval(10);
        bluePath.setCoords(Arrays.asList(
                    new com.naver.maps.geometry.LatLng(36.7844867, 127.0140666),
                    new com.naver.maps.geometry.LatLng(36.7843260, 127.0147737),
                    new com.naver.maps.geometry.LatLng(36.7839874, 127.0165544),
                    new com.naver.maps.geometry.LatLng(36.7838816, 127.0169782),
                    new com.naver.maps.geometry.LatLng(36.7838673, 127.0171891),
                    new com.naver.maps.geometry.LatLng(36.7848166, 127.0167797),
                    new com.naver.maps.geometry.LatLng(36.7860262, 127.0162594),
                    new com.naver.maps.geometry.LatLng(36.7874649, 127.0156599),
                    new com.naver.maps.geometry.LatLng(36.7884963, 127.0152368),
                    new com.naver.maps.geometry.LatLng(36.7891117, 127.0149712),
                    new com.naver.maps.geometry.LatLng(36.7892827, 127.0148700),
                    new com.naver.maps.geometry.LatLng(36.7896108, 127.0145411),
                    new com.naver.maps.geometry.LatLng(36.7897064, 127.0143292),
                    new com.naver.maps.geometry.LatLng(36.7898890, 127.0130933),
                    new com.naver.maps.geometry.LatLng(36.7899623, 127.0124774),
                    new com.naver.maps.geometry.LatLng(36.7901849, 127.0108711),
                    new com.naver.maps.geometry.LatLng(36.7903240, 127.0098727),
                    new com.naver.maps.geometry.LatLng(36.7905495, 127.0080833),
                    new com.naver.maps.geometry.LatLng(36.7908011, 127.0077165),
                    new com.naver.maps.geometry.LatLng(36.7910245, 127.0075693),
                    new com.naver.maps.geometry.LatLng(36.7914001, 127.0076833),
                    new com.naver.maps.geometry.LatLng(36.7924499, 127.0080763),
                    new com.naver.maps.geometry.LatLng(36.7932280, 127.0083549),
                    new com.naver.maps.geometry.LatLng(36.7948459, 127.0089098),
                    new com.naver.maps.geometry.LatLng(36.7951608, 127.0089487),
                    new com.naver.maps.geometry.LatLng(36.7953805, 127.0090834),
                    new com.naver.maps.geometry.LatLng(36.7954967, 127.0092430),
                    new com.naver.maps.geometry.LatLng(36.7958586, 127.0108892),
                    new com.naver.maps.geometry.LatLng(36.7959676, 127.0114012),
                    new com.naver.maps.geometry.LatLng(36.7964377, 127.0139677),
                    new com.naver.maps.geometry.LatLng(36.7971323, 127.0180434),
                    new com.naver.maps.geometry.LatLng(36.7974123, 127.0196547),
                    new com.naver.maps.geometry.LatLng(36.7974910, 127.0205566),
                    new com.naver.maps.geometry.LatLng(36.7974617, 127.0216851),
                    new com.naver.maps.geometry.LatLng(36.7974477, 127.0218839),
                    new com.naver.maps.geometry.LatLng(36.7973618, 127.0223439),
                    new com.naver.maps.geometry.LatLng(36.7972182, 127.0229354),
                    new com.naver.maps.geometry.LatLng(36.7968598, 127.0239476),
                    new com.naver.maps.geometry.LatLng(36.7945696, 127.0282073),
                    new com.naver.maps.geometry.LatLng(36.7937046, 127.0300013),
                    new com.naver.maps.geometry.LatLng(36.7932978, 127.0311007),
                    new com.naver.maps.geometry.LatLng(36.7928860, 127.0328076),
                    new com.naver.maps.geometry.LatLng(36.7927450, 127.0337363),
                    new com.naver.maps.geometry.LatLng(36.7926438, 127.0349953),
                    new com.naver.maps.geometry.LatLng(36.7926596, 127.0362824),
                    new com.naver.maps.geometry.LatLng(36.7930734, 127.0405934),
                    new com.naver.maps.geometry.LatLng(36.7930650, 127.0420223),
                    new com.naver.maps.geometry.LatLng(36.7927659, 127.0433068),
                    new com.naver.maps.geometry.LatLng(36.7922843, 127.0443726),
                    new com.naver.maps.geometry.LatLng(36.7919411, 127.0448990),
                    new com.naver.maps.geometry.LatLng(36.7905417, 127.0465780),
                    new com.naver.maps.geometry.LatLng(36.7900751, 127.0473270),
                    new com.naver.maps.geometry.LatLng(36.7897617, 127.0480201),
                    new com.naver.maps.geometry.LatLng(36.7894054, 127.0490809),
                    new com.naver.maps.geometry.LatLng(36.7892510, 127.0496525),
                    new com.naver.maps.geometry.LatLng(36.7890617, 127.0505390),
                    new com.naver.maps.geometry.LatLng(36.7889653, 127.0515931),
                    new com.naver.maps.geometry.LatLng(36.7888461, 127.0533030),
                    new com.naver.maps.geometry.LatLng(36.7888148, 127.0536267),
                    new com.naver.maps.geometry.LatLng(36.7900018, 127.0539555),
                    new com.naver.maps.geometry.LatLng(36.7912016, 127.0543362),
                    new com.naver.maps.geometry.LatLng(36.7918058, 127.0545036),
                    new com.naver.maps.geometry.LatLng(36.7927238, 127.0547588),
                    new com.naver.maps.geometry.LatLng(36.7937924, 127.0550253),
                    new com.naver.maps.geometry.LatLng(36.7953125, 127.0554159),
                    new com.naver.maps.geometry.LatLng(36.7961102, 127.0557160),
                    new com.naver.maps.geometry.LatLng(36.7970273, 127.0561418),
                    new com.naver.maps.geometry.LatLng(36.7975570, 127.0564348),
                    new com.naver.maps.geometry.LatLng(36.7980881, 127.0567869),
                    new com.naver.maps.geometry.LatLng(36.7986838, 127.0572053),
                    new com.naver.maps.geometry.LatLng(36.7987657, 127.0573920),
                    new com.naver.maps.geometry.LatLng(36.7987571, 127.0581635),
                    new com.naver.maps.geometry.LatLng(36.7987506, 127.0596327),
                    new com.naver.maps.geometry.LatLng(36.7987595, 127.0612916),
                    new com.naver.maps.geometry.LatLng(36.7987429, 127.0631662),
                    new com.naver.maps.geometry.LatLng(36.7987721, 127.0646360),
                    new com.naver.maps.geometry.LatLng(36.7987551, 127.0650425),
                    new com.naver.maps.geometry.LatLng(36.7990763, 127.0657200),
                    new com.naver.maps.geometry.LatLng(36.7994938, 127.0661575),
                    new com.naver.maps.geometry.LatLng(36.8006114, 127.0667519),
                    new com.naver.maps.geometry.LatLng(36.8012860, 127.0670852),
                    new com.naver.maps.geometry.LatLng(36.8016439, 127.0674500),
                    new com.naver.maps.geometry.LatLng(36.8024463, 127.0688846),
                    new com.naver.maps.geometry.LatLng(36.8029787, 127.0696776),
                    new com.naver.maps.geometry.LatLng(36.8028753, 127.0699525),
                    new com.naver.maps.geometry.LatLng(36.8017518, 127.0705590),
                    new com.naver.maps.geometry.LatLng(36.8009894, 127.0706287),
                    new com.naver.maps.geometry.LatLng(36.8006143, 127.0706492),
                    new com.naver.maps.geometry.LatLng(36.8001947, 127.0708410),
                    new com.naver.maps.geometry.LatLng(36.7999051, 127.0711752)
            ));
        bluePath.setMap(naverMap);


            // Firebase Realtime Database에서 위치 정보 가져오기
        MarkOnMap(databaseReference33);
        MarkOnMap(databaseReference34);
        MarkOnMap(databaseReference35);
        MarkOnMap(databaseReference36);
        MarkOnMap(databaseReference37);
        MarkOnMap(databaseReference38);
        MarkOnMap(databaseReference39);
        MarkOnMap(databaseReference40);

        // 초기 위치 설정
        com.naver.maps.geometry.LatLng initialLocation = new LatLng(36.7997761, 127.0748502);
        CameraUpdate cameraUpdate = CameraUpdate.scrollTo(initialLocation);
        naverMap.moveCamera(cameraUpdate);
    }
}