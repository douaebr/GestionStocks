package com.example.gestiondesstocks.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "produits")
public class Produit {

    @PrimaryKey(autoGenerate = true)
    public int code; // clé primaire auto-générée

    public String nom;
    public int quantite;

    public Produit(String nom, int quantite) {
        this.nom = nom;
        this.quantite = quantite;
    }
}
