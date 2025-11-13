package com.example.rindoapp;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.List;

public class FavoritosActivity extends AppCompatActivity {

    private LinearLayout layoutFavoritos;
    private FraseDb db;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favoritos);

        layoutFavoritos = findViewById(R.id.layoutFavoritos);

        db = Room.databaseBuilder(getApplicationContext(), FraseDb.class, "frases.db")
                .allowMainThreadQueries().build();

        carregarFrases();
}

    private void carregarFrases() {

        layoutFavoritos.removeAllViews();

        List<Frase> lista = db.fraseDAO().listar();

        for (Frase frase : lista){
            TextView txt = new TextView(this);
            txt.setText(". " + frase.getTexto());
            txt.setTextSize(18);
            txt.setTextColor(Color.WHITE);
            txt.setPadding(16, 16, 16, 16);

            txt.setOnLongClickListener(v -> {
                db.fraseDAO().deletar(frase);
                Toast.makeText(this, "Frase removida!", Toast.LENGTH_SHORT).show();
                carregarFrases(); // Atualiza lista
                return true;
            });

            layoutFavoritos.addView(txt);
        }

    }
}
