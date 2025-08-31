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

public class FruitsActivity extends AppCompatActivity {
    private Button bbut;
    private ListView listView;
    private TextToSpeech tts;

    int[] fruitimages = {
            R.drawable.apple,
            R.drawable.banana,
            R.drawable.coconut,
            R.drawable.grapes,
            R.drawable.orange,
            R.drawable.kiwi,
            R.drawable.mango,
            R.drawable.papaya,
            R.drawable.pomegranate,
            R.drawable.strawberry,
            R.drawable.watermelon,
            R.drawable.tomato,
            R.drawable.potato,
            R.drawable.cabbage,
            R.drawable.carrot,
            R.drawable.corn
    };

    String[] fruit = {
            "Apple",
            "Banana",
            "Coconut",
            "Grapes",
            "Orange",
            "Kiwi",
            "Mango",
            "Papaya",
            "Pomegranate",
            "Strawberry",
            "Watermelon",
            "Tomato",
            "Potato",
            "Cabbage",
            "Carrot",
            "Corn"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fruits);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bbut = findViewById(R.id.backbut);
        listView = findViewById(R.id.listview);

        CustomAdapter adapter = new CustomAdapter(this, fruit, fruitimages);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            String word = fruit[position];
            tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null);
        });

        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.ENGLISH);
            }
        });

        bbut.setOnClickListener(v -> {
            Intent intent = new Intent(FruitsActivity.this, MenuActivity.class);
            startActivity(intent);
        });
    }
}