package com.example.gestiondesstocks;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import com.example.gestiondesstocks.adapter.ProduitAdapter;
import com.example.gestiondesstocks.database.AppDatabase;
import com.example.gestiondesstocks.model.Produit;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText etNom, etQuantite;
    Button btnAjouter;
    RecyclerView rvProduits;
    ProduitAdapter adapter;
    List<Produit> produitList = new ArrayList<>();
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNom = findViewById(R.id.etNom);
        etQuantite = findViewById(R.id.etQuantite);
        btnAjouter = findViewById(R.id.btnAjouter);
        rvProduits = findViewById(R.id.rvProduits);

        db = Room.databaseBuilder(getApplicationContext(),
                AppDatabase.class, "gestionstock.db").allowMainThreadQueries().build();

        produitList = db.produitDao().getAllProduits();

        adapter = new ProduitAdapter(produitList);
        rvProduits.setLayoutManager(new LinearLayoutManager(this));
        rvProduits.setAdapter(adapter);

        btnAjouter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nom = etNom.getText().toString();
                int quantite = Integer.parseInt(etQuantite.getText().toString());

                Produit produit = new Produit(nom, quantite);
                db.produitDao().insert(produit);

                produitList.clear();
                produitList.addAll(db.produitDao().getAllProduits());
                adapter.notifyDataSetChanged();
            }
        });
    }
}
