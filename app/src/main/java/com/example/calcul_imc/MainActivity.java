package com.example.calcul_imc;


import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPrenom, etPoids, etTaille;
    RadioGroup rgSexe;
    RadioButton radioMr, radioMme;
    TextView tvResult;
    Button btnSend, btnCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison avec les éléments XML
        etPrenom = findViewById(R.id.etPrenom);
        etPoids = findViewById(R.id.etPoids);
        etTaille = findViewById(R.id.etTaille);
        rgSexe = findViewById(R.id.rgSexe);
        radioMr = findViewById(R.id.radioMr);
        radioMme = findViewById(R.id.radioMme);
        tvResult = findViewById(R.id.tvResult);
        btnSend = findViewById(R.id.btnSend);
        btnCancel = findViewById(R.id.btnCancel);

        // Bouton Send : Calcul de l'IMC
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String prenom = etPrenom.getText().toString().trim();
                String poidsStr = etPoids.getText().toString().trim();
                String tailleStr = etTaille.getText().toString().trim();
                int selectedSexeId = rgSexe.getCheckedRadioButtonId();

                if (!prenom.isEmpty() && !poidsStr.isEmpty() && !tailleStr.isEmpty() && selectedSexeId != -1) {

                    double poids = Double.parseDouble(poidsStr);
                    double taille = Double.parseDouble(tailleStr);
                    double imc = poids / (taille * taille);
                    String etat;

                    if (imc < 18.5)
                        etat = "en insuffisance pondérale";
                    else if (imc < 24.9)
                        etat = "de poids normal";
                    else if (imc < 29.9)
                        etat = "en surpoids";
                    else
                        etat = "en obésité";

                    String message;
                    if (selectedSexeId == R.id.radioMr)
                        message = "Bonjour Monsieur " + prenom + " ! Vous êtes " + etat + ".";
                    else
                        message = "Bonjour Madame " + prenom + " ! Vous êtes " + etat + ".";

                    tvResult.setText(message);

                } else {
                    Toast.makeText(MainActivity.this, "Veuillez remplir tous les champs et sélectionner votre sexe.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etPrenom.setText("");
                etPoids.setText("");
                etTaille.setText("");
                rgSexe.clearCheck();
                tvResult.setText("");
            }
        });
    }
}
