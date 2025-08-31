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

public class ShapesActivity extends AppCompatActivity {
    private Button bbut;
    private ListView listView;
    private TextToSpeech tts;

    int[] shapeImages = {
            R.drawable.circle,
            R.drawable.square,
            R.drawable.triangle,
            R.drawable.rectangle,
            R.drawable.star,
            R.drawable.oval,
            R.drawable.heart,
            R.drawable.diamond,
            R.drawable.pentagon,
            R.drawable.hexagon
    };

    String[] shapes = {
            "Circle",
            "Square",
            "Triangle",
            "Rectangle",
            "Star",
            "Oval",
            "Heart",
            "Diamond",
            "Pentagon",
            "Hexagon"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shapes);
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

        bbut.setOnClickListener(v -> {
            Intent intent = new Intent(ShapesActivity.this, MenuActivity.class);
            startActivity(intent);
        });

        CustomAdapter adapter = new CustomAdapter(this, shapes, shapeImages);
        listView.setAdapter(adapter);


        // Set click listener to pronounce the word
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String word = shapes[position];
            tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null);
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