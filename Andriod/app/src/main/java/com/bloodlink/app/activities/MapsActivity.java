package com.bloodlink.app.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.database.DatabaseHelper;
import com.bloodlink.app.session.SessionManager;

import org.osmdroid.config.Configuration;
import org.osmdroid.events.MapEventsReceiver;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.MapEventsOverlay;
import org.osmdroid.views.overlay.Marker;

public class MapsActivity extends AppCompatActivity {

    private MapView map;
    private Button btnSaveLocation;

    private GeoPoint selectedPoint;

    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().load(
                getApplicationContext(),
                getSharedPreferences("osm", MODE_PRIVATE));

        setContentView(R.layout.activity_maps);

        // Initialize
        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        map = findViewById(R.id.map);
        btnSaveLocation = findViewById(R.id.btnSaveLocation);

        map.setTileSource(TileSourceFactory.MAPNIK);
        map.setMultiTouchControls(true);

        GeoPoint dhaka = new GeoPoint(23.8103, 90.4125);

        map.getController().setZoom(12.0);
        map.getController().setCenter(dhaka);

        Marker marker = new Marker(map);
        marker.setPosition(dhaka);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);

        map.getOverlays().add(marker);

        selectedPoint = dhaka;

        MapEventsReceiver receiver = new MapEventsReceiver() {

            @Override
            public boolean singleTapConfirmedHelper(GeoPoint p) {

                selectedPoint = p;

                marker.setPosition(p);

                map.invalidate();

                Toast.makeText(
                        MapsActivity.this,
                        "Selected Location\nLatitude : "
                                + p.getLatitude()
                                + "\nLongitude : "
                                + p.getLongitude(),
                        Toast.LENGTH_SHORT
                ).show();

                return true;
            }

            @Override
            public boolean longPressHelper(GeoPoint p) {
                return false;
            }
        };

        map.getOverlays().add(new MapEventsOverlay(receiver));

        btnSaveLocation.setOnClickListener(v -> {

            int userId = sessionManager.getUserId();

            boolean success = databaseHelper.saveLocation(
                    userId,
                    selectedPoint.getLatitude(),
                    selectedPoint.getLongitude(),
                    "Selected From Map"
            );

            if (success) {

                Toast.makeText(
                        MapsActivity.this,
                        "Location Saved Successfully",
                        Toast.LENGTH_SHORT
                ).show();

                finish();

            } else {

                Toast.makeText(
                        MapsActivity.this,
                        "Failed to Save Location",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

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