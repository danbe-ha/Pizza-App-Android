package com.example.pizzaapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzaapp.R;

public class SplashActivity extends AppCompatActivity {
    private ProgressBar pb;
    private TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        pb = findViewById(R.id.splash_progress);
        tv = findViewById(R.id.loading_txt);

        // Thread pour animer la barre de progression
        new Thread(() -> {
            try {
                for (int i = 0; i <= 100; i += 2) {
                    int finalI = i;
                    runOnUiThread(() -> {
                        pb.setProgress(finalI);
                        if(finalI > 50) tv.setText("Ajout des ingrédients...");
                        if(finalI > 80) tv.setText("Cuisson au feu de bois...");
                    });
                    Thread.sleep(60); // Vitesse du chargement
                }
                startActivity(new Intent(SplashActivity.this, ListPizzaActivity.class));
                finish();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}