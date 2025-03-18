package com.example.demetra.activity;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;


import com.example.demetra.R;
import com.example.demetra.view.CropsView;
import com.example.demetra.view.HomePageView;
import com.example.demetra.view.LoginView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.setContentView(R.layout.activity_main);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(navListener);

        // Carica il primo fragment di default
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomePageView())
                    .commit();
        }
    }
    private final  BottomNavigationView.OnItemSelectedListener navListener =
            new NavigationBarView.OnItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    Fragment selectedFragment = null;
                    boolean slideRight = false;

                    switch (item.getItemId()) {
                        case R.id.nav_home:
                            selectedFragment = new HomePageView();
                            break;
                        case R.id.nav_statistics:
                            selectedFragment = new CropsView();
                            break;
//                        case R.id.nav_routines:
//                            selectedFragment = new RoutinesFragment();
//                            break;
//                        case R.id.nav_settings:
//                            selectedFragment = new SettingsFragment();
//                            break;
                    }
                    // Se il fragment selezionato è diverso da quello corrente, imposta le animazioni
                    FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();

                    if (selectedFragment instanceof HomePageView) {
                        // HomePageView è il fragment principale, naviga a destra
                        slideRight = false;
                    } else if (selectedFragment instanceof CropsView) {
                        // Naviga a sinistra per CropsView
                        slideRight = true;
                    }

                    // Imposta le animazioni in base alla direzione
                    if (slideRight) {
                        transaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
                    } else {
                        transaction.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_right);
                    }

                    transaction.replace(R.id.fragment_container, selectedFragment);
                    transaction.addToBackStack(null);  // Aggiungi alla back stack se vuoi la navigazione indietro
                    transaction.commit();
                    return true;
                }
            };

}
