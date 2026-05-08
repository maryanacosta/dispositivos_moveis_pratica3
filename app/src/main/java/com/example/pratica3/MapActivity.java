package com.example.pratica3;

import android.Manifest;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private DatabaseHelper dbHelper;
    private final LatLng[] coordinates = {
            new LatLng(-21.545526, -43.006350), // Natal
            new LatLng(-20.757361, -42.878844), // Viçosa
            new LatLng(-20.764867, -42.868460)  // DPI
    };
    private final String[] names = {"Minha casa natal", "Minha casa Viçosa", "DPI/UFV"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);
        dbHelper = new DatabaseHelper(this);
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        configurarLocalizacaoAtual();

        int id = getIntent().getIntExtra("ponto_id", 0);
        updateMap(id);
    }

    private void configurarLocalizacaoAtual() {
        // Verifica se temos permissão de GPS
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            // ESTA LINHA CRIA O BOTÃO DE MIRA NO CANTO SUPERIOR DIREITO
            mMap.setMyLocationEnabled(true);
            mMap.getUiSettings().setMyLocationButtonEnabled(true);
        } else {
            // Solicita a permissão ao usuário
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
        }
    }

    // Método que roda logo após o usuário clicar em "Permitir" ou "Negar"
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100 && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            // Se o usuário permitiu, ativa o botão agora!
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                mMap.setMyLocationEnabled(true);
            }
        }
    }

    public void onButtonClick(View v) {
        if (v.getId() == R.id.btn1) updateMap(0);
        else if (v.getId() == R.id.btn2) updateMap(1);
        else if (v.getId() == R.id.btn3) updateMap(2);
    }

    private void updateMap(int id) {
        LatLng pos = coordinates[id];
        mMap.clear();
        mMap.addMarker(new MarkerOptions().position(pos).title(names[id]));
        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(pos, 15));
        saveLog(names[id], pos.latitude, pos.longitude);
    }

    private void saveLog(String msg, double lat, double lng) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("msg", msg);
        cv.put("lat", lat);
        cv.put("lng", lng);
        db.insert("Logs", null, cv);
    }
}