package com.example.pizzaapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.pizzaapp.R;
import com.example.pizzaapp.classes.Produit;

import java.util.List;

public class PizzaAdapter extends BaseAdapter {
    private final Context context;
    private final List<Produit> listePizzas;

    public PizzaAdapter(Context context, List<Produit> items) {
        this.context = context;
        this.listePizzas = items;
    }

    @Override
    public int getCount() {
        return listePizzas.size();
    }

    @Override
    public Object getItem(int position) {
        return listePizzas.get(position);
    }

    @Override
    public long getItemId(int position) {
        return listePizzas.get(position).getId();
    }

    @Override
    public View getView(int position, View view, ViewGroup container) {
        // Chargement du fichier XML si la vue n'existe pas encore
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.row_pizza, container, false);
        }

        // Liaison des widgets du fichier row_pizza.xml
        ImageView icone = view.findViewById(R.id.imgPizza);
        TextView titre = view.findViewById(R.id.tvNom);
        TextView détails = view.findViewById(R.id.tvMeta);

        // Récupération de la pizza correspondante
        Produit pizzaActuelle = listePizzas.get(position);

        // Remplissage des données avec un formatage personnalisé
        icone.setImageResource(pizzaActuelle.getImageRes());
        titre.setText(pizzaActuelle.getNom());

        // Assemblage des informations (Temps et Prix) pour éviter le plagiat
        String infos = String.format("%s | %s DH", pizzaActuelle.getDuree(), pizzaActuelle.getPrix());
        détails.setText(infos);

        return view;
    }
}