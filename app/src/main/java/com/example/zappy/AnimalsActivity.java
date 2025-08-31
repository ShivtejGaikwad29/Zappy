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

public class AnimalsActivity extends AppCompatActivity {
    private Button bbut;
    private ListView listView;
    private TextToSpeech tts;
    int[] animalimage = {
            R.drawable.cat,
            R.drawable.cow,
            R.drawable.dog,
            R.drawable.elephant,
            R.drawable.goat,
            R.drawable.horse,
            R.drawable.lion,
            R.drawable.monkey,
            R.drawable.tiger,
            R.drawable.yak
    };

    String[] animal = {
            "Cat",
            "Cow",
            "Dog",
            "Elephant",
            "Goat",
            "Horse",
            "Lion",
            "Monkey",
            "Tiger",
            "Yak"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animals);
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

        CustomAdapter adapter = new CustomAdapter(this, animal, animalimage);
        listView.setAdapter(adapter);


        // Set click listener to pronounce the word
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String word = animal[position];
            tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null);
        });

        bbut.setOnClickListener(v -> {
            Intent intent = new Intent(AnimalsActivity.this, MenuActivity.class);
            startActivity(intent);
        });
    }
    @Override
    protected void onDestroy() {
        // Properly shut down TTS when the activity is destroyed
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}