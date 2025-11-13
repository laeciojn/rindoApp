package com.example.rindoapp;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface FraseDAO {

    @Insert
    void inserir(Frase frase);

    @Update
    void updateFrase(Frase frase);

    @Delete
    void deletar(Frase frase);

    @Query("SELECT * FROM frases ORDER BY id DESC")
    List<Frase> listar();
}
