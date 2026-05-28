package com.example.tiendaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductosFragment extends Fragment {

    RecyclerView recyclerView;
    ProductoAdapter adapter;
    List<Producto> listaProductos;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.activity_productos_fragment,
                container,
                false
        );

        recyclerView = view.findViewById(R.id.recyclerProductos);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        listaProductos = DataRepository.obtenerProductos();

        if(listaProductos.isEmpty()){

            DataRepository.agregarProducto(

                    new Producto(
                            "Laptop",
                            15000,
                            android.R.drawable.ic_menu_gallery
                    )
            );

            DataRepository.agregarProducto(

                    new Producto(
                            "Mouse",
                            300,
                            android.R.drawable.ic_menu_camera
                    )
            );

            DataRepository.agregarProducto(

                    new Producto(
                            "Teclado",
                            600,
                            android.R.drawable.ic_menu_slideshow
                    )
            );
        }

        adapter = new ProductoAdapter(listaProductos);

        recyclerView.setAdapter(adapter);

        Button btnAgregar = view.findViewById(R.id.btnAgregar);

        btnAgregar.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            getContext(),
                            AgregarProductoActivity.class
                    )
            );
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        adapter.notifyDataSetChanged();
    }
}