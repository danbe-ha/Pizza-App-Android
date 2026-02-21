package com.example.pizzaapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.pizzaapp.R;
import com.example.pizzaapp.classes.Produit;
import com.example.pizzaapp.service.ProduitService;

public class PizzaDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pizza_detail);

        // 1. Récupération de l'identifiant envoyé depuis la liste
        long pizzaId = getIntent().getLongExtra("pizza_id", -1);

        // 2. Extraction des données via le service Singleton
        Produit pizzaSelectionnee = ProduitService.getInstance().findById(pizzaId);

        // 3. Initialisation des composants de l'interface
        ImageView imagePizza = findViewById(R.id.img);
        TextView nomPizza = findViewById(R.id.title);
        TextView infosMeta = findViewById(R.id.meta);
        TextView listeIngredients = findViewById(R.id.ingredients);
        TextView descriptionTexte = findViewById(R.id.desc);
        TextView etapesPreparation = findViewById(R.id.steps);
        ImageButton shareBtn = findViewById(R.id.btn_share);

        // 4. Vérification et affichage des données
        if (pizzaSelectionnee != null) {
            imagePizza.setImageResource(pizzaSelectionnee.getImageRes());
            nomPizza.setText(pizzaSelectionnee.getNom());

            // Affichage élégant de la durée et du tarif
            String resume = String.format("%s | %s DH", pizzaSelectionnee.getDuree(), pizzaSelectionnee.getPrix());
            infosMeta.setText(resume);

            listeIngredients.setText(pizzaSelectionnee.getIngredients());
            descriptionTexte.setText(pizzaSelectionnee.getDescription());
            etapesPreparation.setText(pizzaSelectionnee.getEtapes());

            // 5. Logique du bouton de partage (WhatsApp, Email, etc.)
            shareBtn.setOnClickListener(v -> {
                String contenuPartage = "Découvre cette recette sur Pizza App : " + pizzaSelectionnee.getNom() +
                        "\n\nIngrédients nécessaires :\n" + pizzaSelectionnee.getIngredients();

                Intent intentPartage = new Intent(Intent.ACTION_SEND);
                intentPartage.setType("text/plain");
                intentPartage.putExtra(Intent.EXTRA_TEXT, contenuPartage);

                // Lance le sélecteur d'applications de partage
                startActivity(Intent.createChooser(intentPartage, "Partager via :"));
            });

        } else {
            nomPizza.setText("Erreur : La pizza est introuvable.");
        }
    }
}