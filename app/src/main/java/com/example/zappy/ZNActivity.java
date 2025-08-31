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

public class ZNActivity extends AppCompatActivity {

    private ListView listView;
    private TextToSpeech tts;
    private Button bbut;

    int[] numbers = {
            R.drawable.zero,
            R.drawable.one,
            R.drawable.two,
            R.drawable.three,
            R.drawable.four,
            R.drawable.five,
            R.drawable.six,
            R.drawable.seven,
            R.drawable.eight,
            R.drawable.nine
    };

    String number[] = {
            "Zero",      // 0
            "One",       // 1
            "Two",       // 2
            "Three",     // 3
            "Four",      // 4
            "Five",      // 5
            "Six",       // 6
            "Seven",     // 7
            "Eight",     // 8
            "Nine",      // 9
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_znactivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        listView = findViewById(R.id.listview);
        bbut = findViewById(R.id.backbut);

        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.ENGLISH);
            }
        });

        bbut.setOnClickListener(v -> {
            Intent intent = new Intent(ZNActivity.this, MenuActivity.class);
            startActivity(intent);
        });

        CustomAdapter adapter = new CustomAdapter(this, number, numbers);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            String word = number[position];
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