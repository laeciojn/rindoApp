package com.example.rindoapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

public class MainActivity extends AppCompatActivity {

    private TextView textFrase;
    private Button btnNovaFrase;
    private ImageButton btnFavoritarFrase;
    private ImageButton btnCompartilharFrase;
    private FraseDb db;

    private final String[] frases = {
            "Acordei motivado, mas a cama venceu.",
            "Sou preguiçoso nível profissional.",
            "Café é meu antivírus diário.",
            "Trabalhar dá sono, mas dormir dá trabalho.",
            "Quem cedo madruga passa o dia com sono.",
            "Se preguiça fosse esporte, eu seria campeão.",
            "Meu Wi-Fi cai mais que minha motivação.",
            "Corri atrás dos meus sonhos… mas eles correm muito!"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textFrase = findViewById(R.id.textFrase);
        btnNovaFrase = findViewById(R.id.btnNovaFrase);
        btnFavoritarFrase = findViewById(R.id.btnFavoritarFrase);
        btnCompartilharFrase = findViewById(R.id.btnCompartilharFrase);

        db = Room.databaseBuilder(getApplicationContext(), FraseDb.class, "frases.db")
                .allowMainThreadQueries().build();

        btnNovaFrase.setOnClickListener(v -> {
            int r = new java.util.Random().nextInt(frases.length);
            textFrase.setText(frases[r]);
        });

        btnFavoritarFrase.setOnClickListener(v -> {
            String texto = textFrase.getText().toString();
            if(!texto.isEmpty()){
                db.fraseDAO().inserir(new Frase(texto));
                Toast.makeText(this, "Frase salva nos favoritos.", Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this, "Gere uma frase primeiro.", Toast.LENGTH_SHORT).show();
            }
        });

        btnCompartilharFrase.setOnClickListener(v -> {
            String texto = textFrase.getText().toString();
            if (!texto.isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TEXT, "🤣 Frase do dia: " + texto);
                startActivity(Intent.createChooser(intent, "Compartilhar via"));
            } else {
                Toast.makeText(this, "Nada para compartilhar!", Toast.LENGTH_SHORT).show();
            }
        });

        Intent intent = new Intent(MainActivity.this, FavoritosActivity.class);
        startActivity(intent);

    }
}