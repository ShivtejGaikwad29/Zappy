package com.example.zappy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SoundsActivity extends AppCompatActivity {
    private Button bbut;
    private ListView listView;

    int[] animalImages = {
            R.drawable.bird,
            R.drawable.cat,
            R.drawable.cow,
            R.drawable.dog,
            R.drawable.car,
            R.drawable.drum,
            R.drawable.duck,
            R.drawable.elephant,
            R.drawable.lion,
            R.drawable.tiger,
            R.drawable.train
    };

    int[] animalSounds = {
            R.raw.bird_sound,
            R.raw.cat_meow,
            R.raw.cow_mooing,
            R.raw.dog_bark,
            R.raw.double_car_horn,
            R.raw.drum_beat,
            R.raw.duck_quacking,
            R.raw.elephant_trumpets,
            R.raw.roar,
            R.raw.tiger_roar,
            R.raw.train_whistle
    };

    String[] animalNames = {
            "Bird", "Cat", "Cow", "Dog", "Car Horn", "Drum",
            "Duck", "Elephant", "Lion Roar", "Tiger Roar", "Train Horn"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sounds);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bbut = findViewById(R.id.backbut);
        listView = findViewById(R.id.listview);

        AnimalAdapter adapter = new AnimalAdapter(
                this,
                animalImages,
                animalNames,
                animalSounds
        );

        listView.setAdapter(adapter);

        bbut.setOnClickListener(v -> {
            Intent intent = new Intent(SoundsActivity.this, MenuActivity.class);
            startActivity(intent);
        });
    }
}