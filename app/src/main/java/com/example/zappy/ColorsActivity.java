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

public class ColorsActivity extends AppCompatActivity {
    private Button bbut;
    private ListView listView;
    private TextToSpeech tts;

    int[] colorImages = {
            R.drawable.red,
            R.drawable.blue,
            R.drawable.green,
            R.drawable.yellow,
            R.drawable.orangec,
            R.drawable.purple,
            R.drawable.pink,
            R.drawable.brown,
            R.drawable.black,
            R.drawable.white,
            R.drawable.gray
    };

    String[] colors = {
            "Red",
            "Blue",
            "Green",
            "Yellow",
            "Orange",
            "Purple",
            "Pink",
            "Brown",
            "Black",
            "White",
            "Gray"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_colors);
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
            Intent intent = new Intent(ColorsActivity.this, MenuActivity.class);
            startActivity(intent);
        });

        CustomAdapter adapter = new CustomAdapter(this, colors, colorImages);
        listView.setAdapter(adapter);


        // Set click listener to pronounce the word
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String word = colors[position];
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