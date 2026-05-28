package com.example.tiendaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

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

        loadFragment(new ProductosFragment());

        bottomNavigation.setOnItemSelectedListener(item -> {

            if(item.getItemId() == R.id.nav_productos){

                loadFragment(new ProductosFragment());
                return true;
            }

            if(item.getItemId() == R.id.nav_ventas){

                loadFragment(new VentasFragment());
                return true;
            }

            if(item.getItemId() == R.id.nav_config){

                startActivity(
                        new Intent(this, ConfigActivity.class)
                );

                return true;
            }

            return false;
        });
    }

    private void loadFragment(Fragment fragment){

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .commit();
    }

    public static class AgregarProductoActivity extends AppCompatActivity {

        EditText etNombre, etPrecio;
        Button btnGuardar;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_agregar_producto);

            etNombre = findViewById(R.id.etNombre);
            etPrecio = findViewById(R.id.etPrecio);
            btnGuardar = findViewById(R.id.btnGuardar);

            btnGuardar.setOnClickListener(v -> {

                String nombre = etNombre.getText().toString();

                double precio = Double.parseDouble(
                        etPrecio.getText().toString()
                );

                DataRepository.agregarProducto(
                        new com.example.tiendaapp.Producto(nombre, precio)
                );

                finish();
            });
        }
    }
}