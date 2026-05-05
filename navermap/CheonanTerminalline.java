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


public class CheonanTerminalline extends AppCompatActivity implements OnMapReadyCallback {

    private NaverMap naverMap;
    private DatabaseReference databaseReference17;
    private DatabaseReference databaseReference18;
    private DatabaseReference databaseReference19;
    private DatabaseReference databaseReference20;
    private DatabaseReference databaseReference21;
    private DatabaseReference databaseReference22;
    private DatabaseReference databaseReference23;
    private DatabaseReference databaseReference24;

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
        setContentView(R.layout.activity_cheonan_terminalline);


        Button btnMark1 = (Button) findViewById(R.id.btnmark1);
        Button btnMark2 = (Button) findViewById(R.id.btnmark2);
        Button btnMark3 = (Button) findViewById(R.id.btnmark3);
        Button btnMark4 = (Button) findViewById(R.id.btnmark4);
        Button btnMark5 = (Button) findViewById(R.id.btnmark5);
        Button btnMark6 = (Button) findViewById(R.id.btnmark6);

        // Firebase Realtime Database에 접근
        databaseReference17 = FirebaseDatabase.getInstance().getReference("user17");
        databaseReference18 = FirebaseDatabase.getInstance().getReference("user18");
        databaseReference19 = FirebaseDatabase.getInstance().getReference("user19");
        databaseReference20 = FirebaseDatabase.getInstance().getReference("user20");
        databaseReference21 = FirebaseDatabase.getInstance().getReference("user21");
        databaseReference22 = FirebaseDatabase.getInstance().getReference("user22");
        databaseReference23 = FirebaseDatabase.getInstance().getReference("user23");
        databaseReference24 = FirebaseDatabase.getInstance().getReference("user24");

        btnMark1.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker1, 36.8185134, 127.1106872, R.drawable.baseline_directions_bus_24, 0);



                Toast.makeText(getApplication(), "종합운동장정류소", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.8185134, 127.1106872),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }


        });

        btnMark2.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker2, 36.8233292, 127.1211914, R.drawable.baseline_directions_bus_24, 10);
                Toast.makeText(getApplication(), "그린빌아파트 정류소", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.8233292, 127.1211914),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });

        btnMark3.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker3, 36.8253163, 127.1291120, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "한방병원 건너편정류소", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.8253163, 127.1291120),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });
        btnMark4.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker4, 36.8256239, 127.1403786, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "스타벅스(성정동)정류소", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.8256239, 127.1403786),15)
                        .animate(CameraAnimation.Fly, 3000);

                naverMap.moveCamera(cameraUpdate);
            }
        });
        btnMark5.setOnClickListener(new Button.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setMarker(marker5, 36.8188658, 127.1532874, R.drawable.baseline_directions_bus_24, 0);
                Toast.makeText(getApplication(), "천안터미널 정류소", Toast.LENGTH_SHORT).show();

                CameraUpdate cameraUpdate = CameraUpdate.scrollAndZoomTo(
                                new com.naver.maps.geometry.LatLng(36.8188658, 127.1532874),15)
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
                Toast.makeText(getApplication(), "선문대", Toast.LENGTH_SHORT).show();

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
                new com.naver.maps.geometry.LatLng(36.7956994, 127.0877221),
                new com.naver.maps.geometry.LatLng(36.7958366, 127.0880245),
                new com.naver.maps.geometry.LatLng(36.7964015, 127.0891514),
                new com.naver.maps.geometry.LatLng(36.7974437, 127.0911440),
                new com.naver.maps.geometry.LatLng(36.7978174, 127.0918447),
                new com.naver.maps.geometry.LatLng(36.7981740, 127.0925461),
                new com.naver.maps.geometry.LatLng(36.7986870, 127.0935613),
                new com.naver.maps.geometry.LatLng(36.7989984, 127.0943180),
                new com.naver.maps.geometry.LatLng(36.7992454, 127.0949664),
                new com.naver.maps.geometry.LatLng(36.7993437, 127.0952447),
                new com.naver.maps.geometry.LatLng(36.7995279, 127.0959733),
                new com.naver.maps.geometry.LatLng(36.7996747, 127.0965724),
                new com.naver.maps.geometry.LatLng(36.7999504, 127.0975789),
                new com.naver.maps.geometry.LatLng(36.8000318, 127.0979742),
                new com.naver.maps.geometry.LatLng(36.8001504, 127.0987846),
                new com.naver.maps.geometry.LatLng(36.8002406, 127.0994216),
                new com.naver.maps.geometry.LatLng(36.8004562, 127.1005763),
                new com.naver.maps.geometry.LatLng(36.8008195, 127.1023740),
                new com.naver.maps.geometry.LatLng(36.8010482, 127.1035029),
                new com.naver.maps.geometry.LatLng(36.8012417, 127.1044759),
                new com.naver.maps.geometry.LatLng(36.8013577, 127.1050482),
                new com.naver.maps.geometry.LatLng(36.8014820, 127.1056473),
                new com.naver.maps.geometry.LatLng(36.8019285, 127.1056778),
                new com.naver.maps.geometry.LatLng(36.8029878, 127.1059353),
                new com.naver.maps.geometry.LatLng(36.8039730, 127.1062874),
                new com.naver.maps.geometry.LatLng(36.8047462, 127.1065167),
                new com.naver.maps.geometry.LatLng(36.8049561, 127.1065392),
                new com.naver.maps.geometry.LatLng(36.8057684, 127.1067926),
                new com.naver.maps.geometry.LatLng(36.8069431, 127.1071406),
                new com.naver.maps.geometry.LatLng(36.8075530, 127.1073324),
                new com.naver.maps.geometry.LatLng(36.8081589, 127.1075319),
                new com.naver.maps.geometry.LatLng(36.8087626, 127.1077183),
                new com.naver.maps.geometry.LatLng(36.8095590, 127.1079674),
                new com.naver.maps.geometry.LatLng(36.8101450, 127.1081418),
                new com.naver.maps.geometry.LatLng(36.8112641, 127.1084764),
                new com.naver.maps.geometry.LatLng(36.8122852, 127.1087664),
                new com.naver.maps.geometry.LatLng(36.8133565, 127.1090849),
                new com.naver.maps.geometry.LatLng(36.8149621, 127.1095905),
                new com.naver.maps.geometry.LatLng(36.8170241, 127.1102275),
                new com.naver.maps.geometry.LatLng(36.8178236, 127.1104666),
                new com.naver.maps.geometry.LatLng(36.8185134, 127.1106872),
                new com.naver.maps.geometry.LatLng(36.8195956, 127.1110178),
                new com.naver.maps.geometry.LatLng(36.8202730, 127.1112649),
                new com.naver.maps.geometry.LatLng(36.8204816, 127.1113581),
                new com.naver.maps.geometry.LatLng(36.8216478, 127.1116940),
                new com.naver.maps.geometry.LatLng(36.8225989, 127.1119418),
                new com.naver.maps.geometry.LatLng(36.8226706, 127.1121386),
                new com.naver.maps.geometry.LatLng(36.8227283, 127.1124041),
                new com.naver.maps.geometry.LatLng(36.8226746, 127.1132816),
                new com.naver.maps.geometry.LatLng(36.8227162, 127.1138649),
                new com.naver.maps.geometry.LatLng(36.8227232, 127.1144664),
                new com.naver.maps.geometry.LatLng(36.8227149, 127.1152027),
                new com.naver.maps.geometry.LatLng(36.8227114, 127.1156064),
                new com.naver.maps.geometry.LatLng(36.8227490, 127.1166487),
                new com.naver.maps.geometry.LatLng(36.8228818, 127.1179419),
                new com.naver.maps.geometry.LatLng(36.8230144, 127.1188522),
                new com.naver.maps.geometry.LatLng(36.8231207, 127.1197313),
                new com.naver.maps.geometry.LatLng(36.8233292, 127.1211914),
                new com.naver.maps.geometry.LatLng(36.8234170, 127.1220336),
                new com.naver.maps.geometry.LatLng(36.8235651, 127.1233962),
                new com.naver.maps.geometry.LatLng(36.8236515, 127.1239246),
                new com.naver.maps.geometry.LatLng(36.8238544, 127.1244161),
                new com.naver.maps.geometry.LatLng(36.8242073, 127.1256224),
                new com.naver.maps.geometry.LatLng(36.8247709, 127.1273112),
                new com.naver.maps.geometry.LatLng(36.8249049, 127.1278416),
                new com.naver.maps.geometry.LatLng(36.8253163, 127.1291120),
                new com.naver.maps.geometry.LatLng(36.8254698, 127.1295964),
                new com.naver.maps.geometry.LatLng(36.8257647, 127.1305248),
                new com.naver.maps.geometry.LatLng(36.8259430, 127.1310649),
                new com.naver.maps.geometry.LatLng(36.8263911, 127.1324677),
                new com.naver.maps.geometry.LatLng(36.8265081, 127.1327953),
                new com.naver.maps.geometry.LatLng(36.8265293, 127.1329804),
                new com.naver.maps.geometry.LatLng(36.8265256, 127.1331856),
                new com.naver.maps.geometry.LatLng(36.8263713, 127.1340952),
                new com.naver.maps.geometry.LatLng(36.8261067, 127.1353950),
                new com.naver.maps.geometry.LatLng(36.8258498, 127.1371797),
                new com.naver.maps.geometry.LatLng(36.8257916, 127.1376464),
                new com.naver.maps.geometry.LatLng(36.8256883, 127.1388849),
                new com.naver.maps.geometry.LatLng(36.8256284, 127.1395541),
                new com.naver.maps.geometry.LatLng(36.8255916, 127.1401436),
                new com.naver.maps.geometry.LatLng(36.8256239, 127.1403786),
                new com.naver.maps.geometry.LatLng(36.8254706, 127.1423524),
                new com.naver.maps.geometry.LatLng(36.8253544, 127.1437689),
                new com.naver.maps.geometry.LatLng(36.8252878, 127.1447177),
                new com.naver.maps.geometry.LatLng(36.8251257, 127.1451975),
                new com.naver.maps.geometry.LatLng(36.8249381, 127.1475981),
                new com.naver.maps.geometry.LatLng(36.8249438, 127.1479746),
                new com.naver.maps.geometry.LatLng(36.8249827, 127.1486465),
                new com.naver.maps.geometry.LatLng(36.8247760, 127.1501415),
                new com.naver.maps.geometry.LatLng(36.8246214, 127.1527270),
                new com.naver.maps.geometry.LatLng(36.8245863, 127.1536388),
                new com.naver.maps.geometry.LatLng(36.8246118, 127.1548052),
                new com.naver.maps.geometry.LatLng(36.8246217, 127.1554496),
                new com.naver.maps.geometry.LatLng(36.8246236, 127.1559434),
                new com.naver.maps.geometry.LatLng(36.8247366, 127.1563424),
                new com.naver.maps.geometry.LatLng(36.8248099, 127.1577033),
                new com.naver.maps.geometry.LatLng(36.8248265, 127.1587769),
                new com.naver.maps.geometry.LatLng(36.8247830, 127.1591386),
                new com.naver.maps.geometry.LatLng(36.8246708, 127.1594675),
                new com.naver.maps.geometry.LatLng(36.8244653, 127.1598601),
                new com.naver.maps.geometry.LatLng(36.8242997, 127.1601243),
                new com.naver.maps.geometry.LatLng(36.8241059, 127.1603402),
                new com.naver.maps.geometry.LatLng(36.8237554, 127.1605790),
                new com.naver.maps.geometry.LatLng(36.8231464, 127.1609246),
                new com.naver.maps.geometry.LatLng(36.8216459, 127.1621494),
                new com.naver.maps.geometry.LatLng(36.8214499, 127.1621843),
                new com.naver.maps.geometry.LatLng(36.8213705, 127.1621467),
                new com.naver.maps.geometry.LatLng(36.8211673, 127.1619667),
                new com.naver.maps.geometry.LatLng(36.8206974, 127.1611680),
                new com.naver.maps.geometry.LatLng(36.8201686, 127.1602643),
                new com.naver.maps.geometry.LatLng(36.8195664, 127.1592700),
                new com.naver.maps.geometry.LatLng(36.8192250, 127.1586826),
                new com.naver.maps.geometry.LatLng(36.8191807, 127.1585365),
                new com.naver.maps.geometry.LatLng(36.8191224, 127.1581895),
                new com.naver.maps.geometry.LatLng(36.8190657, 127.1571626),
                new com.naver.maps.geometry.LatLng(36.8189719, 127.1556440),
                new com.naver.maps.geometry.LatLng(36.8189123, 127.1545145),
                new com.naver.maps.geometry.LatLng(36.8189005, 127.1541061),
                new com.naver.maps.geometry.LatLng(36.8188658, 127.1532874)
        ));
        greenPath.setMap(naverMap);
        PathOverlay bluePath = new PathOverlay();
        bluePath.setColor(Color.BLUE);
        bluePath.setPatternInterval(10);
        bluePath.setCoords(Arrays.asList(
                new com.naver.maps.geometry.LatLng(36.8188658, 127.1532874),
                new com.naver.maps.geometry.LatLng(36.8187349, 127.1525783),
                new com.naver.maps.geometry.LatLng(36.8186721, 127.1521712),
                new com.naver.maps.geometry.LatLng(36.8189748, 127.1520110),
                new com.naver.maps.geometry.LatLng(36.8193967, 127.1517498),
                new com.naver.maps.geometry.LatLng(36.8195819, 127.1516566),
                new com.naver.maps.geometry.LatLng(36.8197253, 127.1516670),
                new com.naver.maps.geometry.LatLng(36.8199424, 127.1517505),
                new com.naver.maps.geometry.LatLng(36.8206354, 127.1519942),
                new com.naver.maps.geometry.LatLng(36.8216622, 127.1522517),
                new com.naver.maps.geometry.LatLng(36.8229983, 127.1525716),
                new com.naver.maps.geometry.LatLng(36.8244336, 127.1529431),
                new com.naver.maps.geometry.LatLng(36.8247959, 127.1529692),
                new com.naver.maps.geometry.LatLng(36.8248015, 127.1526319),
                new com.naver.maps.geometry.LatLng(36.8248321, 127.1523429),
                new com.naver.maps.geometry.LatLng(36.8249781, 127.1502759),
                new com.naver.maps.geometry.LatLng(36.8250149, 127.1495045),
                new com.naver.maps.geometry.LatLng(36.8249548, 127.1489764),
                new com.naver.maps.geometry.LatLng(36.8249899, 127.1486163),
                new com.naver.maps.geometry.LatLng(36.8252929, 127.1447087),
                new com.naver.maps.geometry.LatLng(36.8254226, 127.1430826),
                new com.naver.maps.geometry.LatLng(36.8254754, 127.1423507),
                new com.naver.maps.geometry.LatLng(36.8256026, 127.1409053),
                new com.naver.maps.geometry.LatLng(36.8256502, 127.1402800),
                new com.naver.maps.geometry.LatLng(36.8257248, 127.1401358),
                new com.naver.maps.geometry.LatLng(36.8259333, 127.1374714),
                new com.naver.maps.geometry.LatLng(36.8259650, 127.1372109),
                new com.naver.maps.geometry.LatLng(36.8262647, 127.1351902),
                new com.naver.maps.geometry.LatLng(36.8264064, 127.1342075),
                new com.naver.maps.geometry.LatLng(36.8263766, 127.1340808),
                new com.naver.maps.geometry.LatLng(36.8265240, 127.1331537),
                new com.naver.maps.geometry.LatLng(36.8265293, 127.1329770),
                new com.naver.maps.geometry.LatLng(36.8265130, 127.1327893),
                new com.naver.maps.geometry.LatLng(36.8263868, 127.1324594),
                new com.naver.maps.geometry.LatLng(36.8260087, 127.1312631),
                new com.naver.maps.geometry.LatLng(36.8254736, 127.1296021),
                new com.naver.maps.geometry.LatLng(36.8252320, 127.1288005),
                new com.naver.maps.geometry.LatLng(36.8247723, 127.1273085),
                new com.naver.maps.geometry.LatLng(36.8242073, 127.1256392),
                new com.naver.maps.geometry.LatLng(36.8240404, 127.1250471),
                new com.naver.maps.geometry.LatLng(36.8238429, 127.1243715),
                new com.naver.maps.geometry.LatLng(36.8236641, 127.1239021),
                new com.naver.maps.geometry.LatLng(36.8235592, 127.1232433),
                new com.naver.maps.geometry.LatLng(36.8234857, 127.1225865),
                new com.naver.maps.geometry.LatLng(36.8234264, 127.1220148),
                new com.naver.maps.geometry.LatLng(36.8233166, 127.1210358),
                new com.naver.maps.geometry.LatLng(36.8230144, 127.1188522),
                new com.naver.maps.geometry.LatLng(36.8229266, 127.1182524),
                new com.naver.maps.geometry.LatLng(36.8227487, 127.1166333),
                new com.naver.maps.geometry.LatLng(36.8227159, 127.1155822),
                new com.naver.maps.geometry.LatLng(36.8227194, 127.1152040),
                new com.naver.maps.geometry.LatLng(36.8227581, 127.1145563),
                new com.naver.maps.geometry.LatLng(36.8228056, 127.1135515),
                new com.naver.maps.geometry.LatLng(36.8229210, 127.1122858),
                new com.naver.maps.geometry.LatLng(36.8228370, 127.1118610),
                new com.naver.maps.geometry.LatLng(36.8208203, 127.1112035),
                new com.naver.maps.geometry.LatLng(36.8195532, 127.1107787),
                new com.naver.maps.geometry.LatLng(36.8184141, 127.1104317),
                new com.naver.maps.geometry.LatLng(36.8172549, 127.1100820),
                new com.naver.maps.geometry.LatLng(36.8159287, 127.1096740),
                new com.naver.maps.geometry.LatLng(36.8148569, 127.1093468),
                new com.naver.maps.geometry.LatLng(36.8128357, 127.1087362),
                new com.naver.maps.geometry.LatLng(36.8117312, 127.1083869),
                new com.naver.maps.geometry.LatLng(36.8103278, 127.1079617),
                new com.naver.maps.geometry.LatLng(36.8097891, 127.1078102),
                new com.naver.maps.geometry.LatLng(36.8084966, 127.1074048),
                new com.naver.maps.geometry.LatLng(36.8077994, 127.1071980),
                new com.naver.maps.geometry.LatLng(36.8066159, 127.1068372),
                new com.naver.maps.geometry.LatLng(36.8049660, 127.1063524),
                new com.naver.maps.geometry.LatLng(36.8045279, 127.1062200),
                new com.naver.maps.geometry.LatLng(36.8040289, 127.1059672),
                new com.naver.maps.geometry.LatLng(36.8028283, 127.1055967),
                new com.naver.maps.geometry.LatLng(36.8020487, 127.1054123),
                new com.naver.maps.geometry.LatLng(36.8017277, 127.1053469),
                new com.naver.maps.geometry.LatLng(36.8015671, 127.1051977),
                new com.naver.maps.geometry.LatLng(36.8014364, 127.1045962),
                new com.naver.maps.geometry.LatLng(36.8011231, 127.1029671),
                new com.naver.maps.geometry.LatLng(36.8007233, 127.1009407),
                new com.naver.maps.geometry.LatLng(36.8005451, 127.0999533),
                new com.naver.maps.geometry.LatLng(36.8002468, 127.0981673),
                new com.naver.maps.geometry.LatLng(36.8001631, 127.0976027),
                new com.naver.maps.geometry.LatLng(36.7997934, 127.0962462),
                new com.naver.maps.geometry.LatLng(36.7994798, 127.0951036),
                new com.naver.maps.geometry.LatLng(36.7989238, 127.0936478),
                new com.naver.maps.geometry.LatLng(36.7983861, 127.0925380),
                new com.naver.maps.geometry.LatLng(36.7980239, 127.0918038),
                new com.naver.maps.geometry.LatLng(36.7975380, 127.0908744),
                new com.naver.maps.geometry.LatLng(36.7967690, 127.0893952),
                new com.naver.maps.geometry.LatLng(36.7961306, 127.0881747),
                new com.naver.maps.geometry.LatLng(36.7958892, 127.0877047),
                new com.naver.maps.geometry.LatLng(36.7956508, 127.0872299),
                new com.naver.maps.geometry.LatLng(36.7952940, 127.0867364),
                new com.naver.maps.geometry.LatLng(36.7948883, 127.0859535),
                new com.naver.maps.geometry.LatLng(36.7947068, 127.0856384),
                new com.naver.maps.geometry.LatLng(36.7949552, 127.0855472),
                new com.naver.maps.geometry.LatLng(36.7951286, 127.0856139),
                new com.naver.maps.geometry.LatLng(36.7954143, 127.0857809),
                new com.naver.maps.geometry.LatLng(36.7957198, 127.0857772),
                new com.naver.maps.geometry.LatLng(36.7964845, 127.0858634),
                new com.naver.maps.geometry.LatLng(36.7967731, 127.0859411),
                new com.naver.maps.geometry.LatLng(36.7971830, 127.0861212),
                new com.naver.maps.geometry.LatLng(36.7975253, 127.0861812),
                new com.naver.maps.geometry.LatLng(36.7975210, 127.0858194),
                new com.naver.maps.geometry.LatLng(36.7975380, 127.0847807),
                new com.naver.maps.geometry.LatLng(36.7975559, 127.0834091),
                new com.naver.maps.geometry.LatLng(36.7975707, 127.0821187),
                new com.naver.maps.geometry.LatLng(36.7975742, 127.0818072),
                new com.naver.maps.geometry.LatLng(36.7976166, 127.0814900),
                new com.naver.maps.geometry.LatLng(36.7977812, 127.0801026),
                new com.naver.maps.geometry.LatLng(36.7976507, 127.0790267),
                new com.naver.maps.geometry.LatLng(36.7978113, 127.0785496),
                new com.naver.maps.geometry.LatLng(36.7980634, 127.0780444),
                new com.naver.maps.geometry.LatLng(36.7994672, 127.0779827),
                new com.naver.maps.geometry.LatLng(36.7994916, 127.0769142),
                new com.naver.maps.geometry.LatLng(36.7994830, 127.0763633),
                new com.naver.maps.geometry.LatLng(36.7994712, 127.0755529),
                new com.naver.maps.geometry.LatLng(36.7994677, 127.0743922),
                new com.naver.maps.geometry.LatLng(36.7994728, 127.0735289),
                new com.naver.maps.geometry.LatLng(36.7994795, 127.0718361),
                new com.naver.maps.geometry.LatLng(36.8001886, 127.0708772)
        ));
        bluePath.setMap(naverMap);







            // Firebase Realtime Database에서 위치 정보 가져오기
        MarkOnMap(databaseReference17);
        MarkOnMap(databaseReference18);
        MarkOnMap(databaseReference19);
        MarkOnMap(databaseReference20);
        MarkOnMap(databaseReference21);
        MarkOnMap(databaseReference22);
        MarkOnMap(databaseReference23);
        MarkOnMap(databaseReference24);

        // 초기 위치 설정
        com.naver.maps.geometry.LatLng initialLocation = new LatLng(36.7997761, 127.0748502);
        CameraUpdate cameraUpdate = CameraUpdate.scrollTo(initialLocation);
        naverMap.moveCamera(cameraUpdate);
    }
}