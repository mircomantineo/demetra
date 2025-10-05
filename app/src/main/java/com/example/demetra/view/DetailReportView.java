package com.example.demetra.view;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.osmdroid.tileprovider.tilesource.OnlineTileSourceBase;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.util.MapTileIndex;
import org.osmdroid.views.MapView;
import com.example.demetra.R;


import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polygon;

import java.util.ArrayList;
import java.util.List;


public class DetailReportView extends Fragment {
    private MapView mapView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Inizializza configurazione osmdroid
        Configuration.getInstance().setUserAgentValue(requireContext().getPackageName());

        View rootView = inflater.inflate(R.layout.detail_report_view, container, false);
        mapView = rootView.findViewById(R.id.map);

        // Impostazioni mappa
        mapView.setTileSource(new OnlineTileSourceBase(
                "EsriWorldImagery",
                0, 19, 256, ".jpg",
                new String[]{"https://services.arcgisonline.com/ArcGIS/rest/services/World_Imagery/MapServer/tile/"},
                "© Esri"
        ) {
            @Override
            public String getTileURLString(long pMapTileIndex) {
                return getBaseUrl()
                        + MapTileIndex.getZoom(pMapTileIndex) + "/"
                        + MapTileIndex.getY(pMapTileIndex) + "/"
                        + MapTileIndex.getX(pMapTileIndex)
                        + mImageFilenameEnding;
            }
        });

        mapView.setMultiTouchControls(true);
        double lat = 36.9083;
        double lon = 15.0579;
        double offset = 0.0001;
        // Posizione iniziale
        GeoPoint startPoint = new GeoPoint(lat, lon); // Roma
        GeoPoint secondPoint = new GeoPoint(lat, lon-offset); // Roma
        mapView.getController().setZoom(20.0);
        mapView.getController().setCenter(startPoint);

        // Aggiungi un marker
        Marker marker = new Marker(mapView);
        marker.setPosition(startPoint);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle("Tomato");

        // Aggiungi un marker
        Marker marker2 = new Marker(mapView);
        marker2.setPosition(secondPoint);
        marker2.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker2.setTitle("Potato");
        mapView.getOverlays().add(marker);
        mapView.getOverlays().add(marker2);
        marker.showInfoWindow();
        marker2.showInfoWindow();
        List<GeoPoint> punti = new ArrayList<>();
        punti.add(new GeoPoint(lat + offset, lon - offset - 0.0001)); // Nord-Ovest
        punti.add(new GeoPoint(lat + offset, lon + offset)); // Nord-Est
        punti.add(new GeoPoint(lat - offset, lon + offset)); // Sud-Est
        punti.add(new GeoPoint(lat - offset, lon - offset - 0.0001)); // Sud-Ovest
        punti.add(new GeoPoint(lat + offset, lon - offset - 0.0001)); // chiusura

        Polygon quadrato = new Polygon(mapView);
        quadrato.setPoints(punti);
        quadrato.setFillColor(0x12121212);  // colore interno semitrasparente
        quadrato.setStrokeColor(Color.RED); // bordo rosso
        quadrato.setStrokeWidth(5);

        mapView.getOverlays().add(quadrato);

        return rootView;
    }


    @Override
    public void onResume() {
        super.onResume();
        mapView.onResume(); // Gestione ciclo di vita
    }

    @Override
    public void onPause() {
        super.onPause();
        mapView.onPause();
    }
}
