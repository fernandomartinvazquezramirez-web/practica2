package com.example.tiendaapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AgregarProductoActivity extends AppCompatActivity {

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

            String precioTexto = etPrecio.getText().toString();

            // VALIDAR
            if(nombre.isEmpty() || precioTexto.isEmpty()){

                Toast.makeText(
                        this,
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // CONVERTIR PRECIO
            double precio = Double.parseDouble(precioTexto);

            // CREAR PRODUCTO
            Producto producto = new Producto(

                    nombre,
                    precio,
                    android.R.drawable.ic_menu_gallery

            );

            // GUARDAR PRODUCTO
            DataRepository.agregarProducto(producto);

            // MENSAJE
            Toast.makeText(
                    this,
                    "Producto agregado",
                    Toast.LENGTH_SHORT
            ).show();

            // CERRAR ACTIVITY
            finish();
        });
    }
}