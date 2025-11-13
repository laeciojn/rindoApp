package com.example.rindoapp;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Frase.class}, version = 1)
public abstract class FraseDb extends RoomDatabase {

    public abstract FraseDAO fraseDAO();
}
