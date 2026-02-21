package com.example.pizzaapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.pizzaapp.R;
import com.example.pizzaapp.adapter.PizzaAdapter;
import com.example.pizzaapp.classes.Produit;
import com.example.pizzaapp.service.ProduitService;

import java.util.List;

public class ListPizzaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_pizza);

        // 1. Liaison avec le composant graphique ListView
        ListView listePizzasView = findViewById(R.id.lvPizzas);

        // 2. Récupération des données via le Service (Singleton)
        ProduitService service = ProduitService.getInstance();
        List<Produit> collectionPizzas = service.findAll();

        // 3. Liaison de l'Adapter personnalisé à la ListView
        PizzaAdapter adapter = new PizzaAdapter(this, collectionPizzas);
        listePizzasView.setAdapter(adapter);

        // 4. Gestion de l'événement de clic sur une ligne
        listePizzasView.setOnItemClickListener((adapterView, view, position, idSelectionne) -> {
            // Création de l'intention pour naviguer vers l'écran de détails
            Intent intentDétail = new Intent(ListPizzaActivity.this, PizzaDetailActivity.class);

            // Passage de l'identifiant de la pizza sélectionnée (clé "pizza_id")
            intentDétail.putExtra("pizza_id", idSelectionne);

            startActivity(intentDétail);
        });
    }
}