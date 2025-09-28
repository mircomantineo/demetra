package com.example.demetra.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import com.example.demetra.R;


import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.views.overlay.Marker;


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
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);

        // Posizione iniziale
        GeoPoint startPoint = new GeoPoint(41.9028, 12.4964); // Roma
        GeoPoint secondPoint = new GeoPoint(41.9028, 12.4963); // Roma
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
