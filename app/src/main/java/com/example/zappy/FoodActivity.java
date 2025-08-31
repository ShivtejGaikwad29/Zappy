package com.example.zappy;

import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class FoodActivity extends AppCompatActivity {
    private Button bbut;
    private ListView listView;
    private TextToSpeech tts;

    int[] foodimages = {
            R.drawable.burger,
            R.drawable.chocolate,
            R.drawable.coke,
            R.drawable.donut,
            R.drawable.milk,
            R.drawable.pizza,
            R.drawable.samosa,
            R.drawable.sprite
    };

    String[] food = {
            "Burger",
            "Chocolate",
            "Coke",
            "Donut",
            "Milk",
            "Pizza",
            "Samosa",
            "Sprite"
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_food);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bbut = findViewById(R.id.backbut);
        listView = findViewById(R.id.listview);

        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.ENGLISH);
            }
        });

        CustomAdapter adapter = new CustomAdapter(this, food, foodimages);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            String word = food[position];
            tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null);
        });

        bbut.setOnClickListener(v -> {
            Intent intent = new Intent(FoodActivity.this, MenuActivity.class);
            startActivity(intent);
        });
    }
}