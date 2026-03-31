package com.example.lab9dev;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private EditText nom, prenom, ville;
    private RadioButton homme;
    private Button add;
    private ListView listView;

    // Adresse IP pour l'émulateur Android (pointe vers le localhost du PC)
    private String insertUrl = "http://10.0.2.2/projet/ws/createEtudiant.php";
    private String loadUrl = "http://10.0.2.2/projet/ws/loadEtudiant.php";

    private RequestQueue requestQueue;
    private List<Etudiant> etudiantList;
    private ArrayAdapter<Etudiant> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nom = findViewById(R.id.nom);
        prenom = findViewById(R.id.prenom);
        ville = findViewById(R.id.ville);
        homme = findViewById(R.id.homme);
        add = findViewById(R.id.add);
        listView = findViewById(R.id.listView);

        etudiantList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, etudiantList);
        listView.setAdapter(adapter);

        requestQueue = Volley.newRequestQueue(this);

        // Charger les données existantes
        loadEtudiants();

        add.setOnClickListener(v -> addEtudiant());
    }

    private void addEtudiant() {
        StringRequest request = new StringRequest(Request.Method.POST, insertUrl,
                response -> {
                    Toast.makeText(MainActivity.this, "Étudiant ajouté !", Toast.LENGTH_SHORT).show();
                    parseJson(response); // Met à jour la liste avec la réponse du serveur
                },
                error -> {
                    Log.e("Volley", "Erreur d'ajout: " + error.toString());
                    Toast.makeText(MainActivity.this, "Erreur de connexion au serveur", Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("nom", nom.getText().toString());
                params.put("prenom", prenom.getText().toString());
                params.put("ville", ville.getText().toString());
                params.put("sexe", homme.isChecked() ? "homme" : "femme");
                return params;
            }
        };
        requestQueue.add(request);
    }

    private void loadEtudiants() {
        StringRequest request = new StringRequest(Request.Method.GET, loadUrl,
                this::parseJson,
                error -> Log.e("Volley", "Erreur de chargement: " + error.toString()));
        requestQueue.add(request);
    }

    private void parseJson(String response) {
        try {
            Gson gson = new Gson();
            Type type = new TypeToken<List<Etudiant>>(){}.getType();
            List<Etudiant> loadedEtudiants = gson.fromJson(response, type);

            etudiantList.clear();
            if (loadedEtudiants != null) {
                etudiantList.addAll(loadedEtudiants);
            }
            adapter.notifyDataSetChanged();
        } catch (Exception e) {
            Log.e("GSON", "Erreur parsing: " + e.getMessage());
        }
    }
}
