package com.example.rindoapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;


@Entity(tableName = "frases")
public class Frase {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String texto;

    public Frase(String texto){
        this.texto = texto;
    }

    public int getId(){
        return id;
    }

    public String getTexto(){
        return texto;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTexto(String texto){
        this.texto = texto;
    }
}
