package com.example.demetra.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;


import com.example.demetra.R;
import com.example.demetra.view.CropsView;
import com.example.demetra.view.HomePageView;
import com.example.demetra.view.LoginView;
import com.example.demetra.view.SettingView;
import com.example.demetra.view.StatisticsView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    private int lastSelectedItem = R.id.nav_home; // Home è il default all'avvio

    //Mappa utilizzata per la corretta navigazione tra i menu
    private final Map<Integer, Integer> navOrder = new HashMap<>() {{
        put(R.id.nav_home, 1);
        put(R.id.nav_statistics, 2);
        put(R.id.nav_crops, 3);
        put(R.id.nav_settings, 4);
    }};


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.setContentView(R.layout.activity_main);

        // Trova la Toolbar e imposta come ActionBar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Trova il TextView per il nome utente
        TextView tvUsername = findViewById(R.id.tvUsername);

        // Recupera il nome utente salvato in SharedPreferences
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String username = prefs.getString("username", "Utente");

        // Imposta il nome utente nella Toolbar
        tvUsername.setText("Hello, " + username + "!");

        //Bottom Navigation
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(navListener);

        // Carica il primo fragment di default
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomePageView())
                    .commit();
        }
    }

    private final BottomNavigationView.OnItemSelectedListener navListener =
            new NavigationBarView.OnItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    Fragment selectedFragment = null;

                    switch (item.getItemId()) {
                        case R.id.nav_home:
                            selectedFragment = new HomePageView();
                            break;
                        case R.id.nav_statistics:
                            selectedFragment = new StatisticsView();
                            break;
                        case R.id.nav_crops:
                            selectedFragment = new CropsView();
                            break;
                        case R.id.nav_settings:
                            selectedFragment = new SettingView();
                            break;
                    }

                    if (selectedFragment == null) return false;

                    FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();

                    // Imposta l'animazione in base alla direzione
                    int currentOrder = navOrder.get(item.getItemId());
                    int lastOrder = navOrder.get(lastSelectedItem);

                    if (currentOrder > lastOrder) {
                        transaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
                    } else if (currentOrder < lastOrder) {
                        transaction.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_right);
                    }

                    // Sostituisci il Fragment
                    transaction.replace(R.id.fragment_container, selectedFragment);
                    transaction.addToBackStack(null); // Per permettere la navigazione indietro
                    transaction.commit();

                    // Aggiorna l'ultimo elemento selezionato
                    lastSelectedItem = item.getItemId();

                    return true;
                }
            };

}
