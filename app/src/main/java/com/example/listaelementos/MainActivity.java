package com.example.listaelementos;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

import androidx.appcompat.app.AppCompatDelegate;
import android.widget.Button;


public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ElementoAdapter adapter;
    List<Elemento> lista;

    Button btnCambiarTema;
    boolean modoOscuro = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCambiarTema = findViewById(R.id.btnCambiarTema);

        btnCambiarTema.setOnClickListener(view -> {

            if (modoOscuro) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                modoOscuro = false;
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                modoOscuro = true;
            }

        });

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        lista = new ArrayList<>();
        lista.add(new Elemento(R.drawable.pizzahut,"Pizza Hut", "La mejor pizza."));
        lista.add(new Elemento(R.drawable.burguerking, "Burguer King", "Una cadena de hamburguesas no muy buena."));
        lista.add(new Elemento(R.drawable.pollocampero, "Pollo Campero", "Buen sabor, precios altos."));
        lista.add(new Elemento(R.drawable.pepsi, "Pepsi", "Mas cantidad, bajo precio."));
        lista.add(new Elemento(R.drawable.cocacola, "Coca-Cola", "Cantidad neutral, precio alto"));
        lista.add(new Elemento(R.drawable.ps, "PlayStation", "La mejor industria de videojuegos."));
        lista.add(new Elemento(R.drawable.hp, "HP", "La cadena comercial de computadoras mas vendidas."));
        lista.add(new Elemento(R.drawable.netflix, "Netflix", "Plataforma de Stream con buenos y pesimos estrenos."));
        lista.add(new Elemento(R.drawable.hbo, "HBO Max", "Plataforma de Stream con buenos y malisimos estrenos."));

        adapter = new ElementoAdapter(lista);
        recyclerView.setAdapter(adapter);
    }
}