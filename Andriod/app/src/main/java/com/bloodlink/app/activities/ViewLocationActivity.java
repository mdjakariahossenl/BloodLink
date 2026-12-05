package com.bloodlink.app.activities;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.database.DatabaseHelper;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class ViewLocationActivity extends AppCompatActivity {

    MapView map;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().load(
                getApplicationContext(),
                getSharedPreferences("osm", MODE_PRIVATE));

        setContentView(R.layout.activity_view_location);

        map = findViewById(R.id.map);

        databaseHelper = new DatabaseHelper(this);

        map.setTileSource(TileSourceFactory.MAPNIK);
        map.setMultiTouchControls(true);

        int userId = getIntent().getIntExtra("userId", -1);

        Cursor cursor = databaseHelper.getDonorLocation(userId);

        if (cursor.moveToFirst()) {

            double lat = cursor.getDouble(0);
            double lng = cursor.getDouble(1);

            GeoPoint point = new GeoPoint(lat, lng);

            map.getController().setZoom(15.0);
            map.getController().setCenter(point);

            Marker marker = new Marker(map);
            marker.setPosition(point);
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
            marker.setTitle("Donor Location");

            map.getOverlays().add(marker);

        } else {

            Toast.makeText(
                    this,
                    "Location Not Found",
                    Toast.LENGTH_SHORT
            ).show();

        }

        cursor.close();
    }

    @Override
    protected void onResume() {
        super.onResume();
        map.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        map.onPause();
    }
}