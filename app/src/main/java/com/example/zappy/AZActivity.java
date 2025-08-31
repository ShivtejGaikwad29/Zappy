package com.example.zappy;

import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class AZActivity extends AppCompatActivity {

    private ListView listView;
    private TextToSpeech tts;
    private Button bbut;

    int[] images = {
            R.drawable.apple,
            R.drawable.ball,
            R.drawable.cat,
            R.drawable.dog,
            R.drawable.elephant,
            R.drawable.fish,
            R.drawable.goat,
            R.drawable.horse,
            R.drawable.icecream,
            R.drawable.joker,
            R.drawable.kite,
            R.drawable.lion,
            R.drawable.monkey,
            R.drawable.nest,
            R.drawable.orange,
            R.drawable.peacock,
            R.drawable.queen,
            R.drawable.rocket,
            R.drawable.sun,
            R.drawable.tiger,
            R.drawable.umbrella,
            R.drawable.violin,
            R.drawable.watch,
            R.drawable.xray,
            R.drawable.yak,
            R.drawable.zebra
    };

    String arr[] = {
            "A - Apple",      // A
            "B - Ball",       // B
            "C - Cat",        // C
            "D - Dog",        // D
            "E - Elephant",   // E
            "F - Fish",       // F
            "G - Goat",       // G
            "H - Horse",      // H
            "I - Ice-cream",  // I
            "J - Joker",      // J
            "K - Kite",       // K
            "L - Lion",       // L
            "M - Monkey",     // M
            "N - Nest",       // N
            "O - Orange",     // O
            "P - Peacock",    // P
            "Q - Queen",      // Q
            "R - Rocket",     // R
            "S - Sun",        // S
            "T - Tiger",      // T
            "U - Umbrella",   // U
            "V - Violin",     // V
            "W - Watch",      // W
            "X - X-Ray",      // X
            "Y - Yak",        // Y
            "Z - Zebra"       // Z
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_azactivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listView = findViewById(R.id.listview);
        bbut = findViewById(R.id.backbut);

        // Initialize TextToSpeech
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.ENGLISH);
            }
        });

        bbut.setOnClickListener(v -> {
            Intent intent = new Intent(AZActivity.this, MenuActivity.class);
            startActivity(intent);
        });

        // Set up the list adapter
        CustomAdapter adapter = new CustomAdapter(this, arr, images);
        listView.setAdapter(adapter);


        // Set click listener to pronounce the word
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String word = arr[position];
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