package com.example.zappy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuActivity extends AppCompatActivity {

    private LinearLayout AtoZ,Zerotonine,Colors,Shapes,Sounds,Animals,Fruit,Food;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        AtoZ = findViewById(R.id.catAlphabets);
        Zerotonine = findViewById(R.id.catNumbers);
        Colors = findViewById(R.id.catcolours);
        Shapes = findViewById(R.id.catShapes);
        Sounds = findViewById(R.id.catSounds);
        Animals = findViewById(R.id.catAnimals);
        Fruit = findViewById(R.id.catVegies);
        Food = findViewById(R.id.catFood);

        AtoZ.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, AZActivity.class);
            startActivity(intent);
        });

        Zerotonine.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this,ZNActivity.class);
            startActivity(intent);
        });

        Colors.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this,ColorsActivity.class);
            startActivity(intent);
        });

        Shapes.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this,ShapesActivity.class);
            startActivity(intent);
        });

        Sounds.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this,SoundsActivity.class);
            startActivity(intent);
        });

        Animals.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this,AnimalsActivity.class);
            startActivity(intent);
        });

        Fruit.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this,FruitsActivity.class);
            startActivity(intent);
        });

        Food.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this,FoodActivity.class);
            startActivity(intent);
        });




    }
}