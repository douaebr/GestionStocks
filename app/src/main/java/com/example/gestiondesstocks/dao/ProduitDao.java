package com.example.gestiondesstocks.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.gestiondesstocks.model.Produit;

import java.util.List;

@Dao
public interface ProduitDao {

    @Insert
    void insert(Produit produit);

    @Query("SELECT * FROM produits")
    List<Produit> getAllProduits();
}
