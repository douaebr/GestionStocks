package com.example.gestiondesstocks.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.gestiondesstocks.dao.ProduitDao;
import com.example.gestiondesstocks.model.Produit;

@Database(entities = {Produit.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract ProduitDao produitDao();
}
