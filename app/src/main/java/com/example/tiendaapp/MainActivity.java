package com.example.tiendaapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        // CARGAR FRAGMENT PRODUCTOS
        loadFragment(new ProductosFragment());

        // MENU INFERIOR
        bottomNavigation.setOnItemSelectedListener(item -> {

            // PRODUCTOS
            if(item.getItemId() == R.id.nav_productos){

                loadFragment(new ProductosFragment());
                return true;
            }

            // VENTAS
            if(item.getItemId() == R.id.nav_ventas){

                loadFragment(new VentasFragment());
                return true;
            }

            // CONFIGURACION
            if(item.getItemId() == R.id.nav_config){

                startActivity(
                        new Intent(
                                this,
                                ConfigActivity.class
                        )
                );

                return true;
            }

            return false;
        });
    }

    // CAMBIAR FRAGMENTS
    private void loadFragment(Fragment fragment){

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .commit();
    }
}