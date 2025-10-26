package com.example.ac_23_10_2025_googlemapsbasickmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap myMap;

    private final LatLng warnes = new LatLng(-17.606355951867755, -63.15267057432504);
    private final LatLng warnes2 = new LatLng(-17.603972716404453, -63.1347963207109);
    private final LatLng warnes3 = new LatLng(-17.60709654949651, -63.15412655155808);
    private final LatLng warnes4 = new LatLng(-17.749073488920196, -63.150306843593654);
    private final LatLng warnes5 = new LatLng(-35.2284652793051, -65.47452057726302);
    private final LatLng warnes6 = new LatLng(-17.783276380900674, -63.18215391694982);
    private final LatLng warnes7 = new LatLng(-17.78411266536625, -63.17808892521969);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        myMap = googleMap;

        myMap.addMarker(new MarkerOptions()
                .position(warnes)
                .title("Mi casa")
                .snippet("Aquí vivo 👪")
                .icon(resizeMarker(R.drawable.marker_casa, 90, 90)));

        myMap.addMarker(new MarkerOptions()
                .position(warnes2)
                .title("Casa de mi tía")
                .snippet("Aquí vive mi tía 👵")
                .icon(resizeMarker(R.drawable.marker_tia, 90, 90)));

        myMap.addMarker(new MarkerOptions()
                .position(warnes3)
                .title("Colegio anterior")
                .snippet("Donde estudié 📚")
                .icon(resizeMarker(R.drawable.marker_colegio, 90, 90)));

        myMap.addMarker(new MarkerOptions()
                .position(warnes4)
                .title("Diversión")
                .snippet("Alasitas y carnavalito 👪")
                .icon(resizeMarker(R.drawable.alasitas, 90, 90)));

        myMap.addMarker(new MarkerOptions()
                .position(warnes5)
                .title("Un gran amigo")
                .snippet("No vive acá pero está en Argentina XD")
                .icon(resizeMarker(R.drawable.amigo, 90, 90)));

        myMap.addMarker(new MarkerOptions()
                .position(warnes6)
                .title("Plaza 24 de Septiembre")
                .snippet("La vieja confiable con las citas")
                .icon(resizeMarker(R.drawable.plaza, 90, 90)));

        myMap.addMarker(new MarkerOptions()
                .position(warnes7)
                .title("CBA")
                .snippet("Aprendí pero poquito, mucha carga horaria :c llegaba a casa a las 11pm")
                .icon(resizeMarker(R.drawable.cba, 90, 90)));

        animarRecorrido();
    }

    private BitmapDescriptor resizeMarker(int resId, int width, int height) {
        Bitmap bitmap = BitmapFactory.decodeResource(getResources(), resId);
        Bitmap resized = Bitmap.createScaledBitmap(bitmap, width, height, false);
        return BitmapDescriptorFactory.fromBitmap(resized);
    }

    private void animarRecorrido() {
        Handler handler = new Handler();

        myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(warnes, 16f), 2000, null);

        handler.postDelayed(() ->
                        myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(warnes2, 16f), 3000, null),
                4000);

        handler.postDelayed(() ->
                        myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(warnes3, 16f), 3000, null),
                8000);

        handler.postDelayed(() ->
                        myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(warnes4, 16f), 3000, null),
                12000);

        handler.postDelayed(() ->
                        myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(warnes5, 16f), 3000, null),
                16000);

        handler.postDelayed(() ->
                        myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(warnes6, 16f), 3000, null),
                20000);

        handler.postDelayed(() ->
                        myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(warnes7, 16f), 3000, null),
                24000);

        handler.postDelayed(this::animarRecorrido, 28000);
    }
}
