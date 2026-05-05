package com.example.navermap;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentManager;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.naver.maps.map.MapFragment;
import com.naver.maps.map.NaverMap;
import com.naver.maps.map.util.FusedLocationSource;


public class MyService extends Service {
    static final int LOCATION_SERVICE_ID = 175;
    static final String ACTION_START_BACKGROUND_SERVICE = "startBackGroundService";
    static final String ACTION_STOP_BACKGROUND_SERVICE = "stopBackGroundService";
    private DatabaseReference databaseReference;
    private FusedLocationProviderClient fusedLocationClient;
    private Context mContext;
    public SharedPreferences prefs;
    //public String user;

    // Firebase Realtime Database에 위치 업데이트
    private LocationCallback mLocationCallback = new LocationCallback() {
        @Override
        public void onLocationResult(@NonNull LocationResult locationResult) {
            super.onLocationResult(locationResult);
            if (locationResult.getLastLocation() != null) {
                Location location = locationResult.getLastLocation();
                updateLocation(location.getLatitude(), location.getLongitude());
            }
        }
    };

    public MyService() {
    }

    public void startLocationService() {
        String channelId = "location_notification_channel";

        // 상단바에 알림 표시
        if(Context.NOTIFICATION_SERVICE!=null){
            NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            Intent resultIntent = new Intent();
            PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, resultIntent, PendingIntent.FLAG_IMMUTABLE);
            NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), channelId);
            builder.setSmallIcon(R.mipmap.ic_launcher);
            builder.setContentTitle("선문대학교 셔틀버스");
            builder.setDefaults(NotificationCompat.DEFAULT_ALL);
            builder.setContentText("백그라운드에서 실행중입니다.");
            builder.setContentIntent(pendingIntent);
            builder.setAutoCancel(false);
            builder.setPriority(NotificationCompat.PRIORITY_MAX);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                if (notificationManager != null && notificationManager.getNotificationChannel(channelId) == null) {
                    NotificationChannel notificationChannel = new NotificationChannel(channelId, "Location Service", NotificationManager.IMPORTANCE_HIGH);
                    notificationChannel.setDescription("This channel is used by location service");
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }

            // 업데이트된 위치 얻어온 후 Firebase Realtime Database에 해당 정보 업데이트
            requestLocationUpdates();

            //포그라운드 실행
            startForeground(LOCATION_SERVICE_ID, builder.build());
        }

    }

    public void stopLocationService() {
        // 위치 갱신 중지
        fusedLocationClient.removeLocationUpdates(mLocationCallback);

        //포그라운드 중지
        stopForeground(true);
        stopSelf();
    }

    @Override
    public void onCreate(){
        super.onCreate();
        FirebaseApp.initializeApp(this);

        mContext=this;

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        if(intent == null){
            return START_STICKY;
        }

        String action = intent.getAction();
        if (action != null) {
            if (action.equals(ACTION_STOP_BACKGROUND_SERVICE)) {
                stopLocationService();
            } else  {
                // Firebase Realtime Database에 접근
                FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
                databaseReference = firebaseDatabase.getReference(action);

                startLocationService();
            }
        }

        return super.onStartCommand(intent, flags, startId);
    }

    private void requestLocationUpdates() {

        // 위치 업데이트 요청
        LocationRequest locationRequest = LocationRequest.create()
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY)
                .setInterval(5000) // 위치 업데이트 간격 (5초)
                .setFastestInterval(3000); // 최소 업데이트 간격 (3초)

        // 위치 정보 권한 확인
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        // 위치 정보 얻어오기
        fusedLocationClient.requestLocationUpdates(locationRequest, mLocationCallback, null);
    }

    private void updateLocation(double latitude, double longitude) {
        // 사용자의 위치 정보를 Firebase에 업데이트
        String userID = databaseReference.push().getKey();
        if (userID != null) {
            databaseReference.child(userID).child("latitude").setValue(latitude);
            databaseReference.child(userID).child("longitude").setValue(longitude);

        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        throw new UnsupportedOperationException("Not yet implemented");
    }
}