package com.example.zappy;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class AnimalAdapter extends BaseAdapter {
    private Context context;
    private int[] images;
    private String[] names;
    private int[] sounds;

    public AnimalAdapter(Context context, int[] images, String[] names, int[] sounds) {
        this.context = context;
        this.images = images;
        this.names = names;
        this.sounds = sounds;
    }

    @Override
    public int getCount() {
        return names.length;
    }

    @Override
    public Object getItem(int position) {
        return names[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_animal, parent, false);
        }

        ImageView imageView = convertView.findViewById(R.id.animalImage);
        TextView textView = convertView.findViewById(R.id.animalName);

        imageView.setImageResource(images[position]);
        textView.setText(names[position]);

        // play sound when clicking the row
        convertView.setOnClickListener(v -> {
            MediaPlayer mp = MediaPlayer.create(context, sounds[position]);
            mp.start();
            mp.setOnCompletionListener(MediaPlayer::release);
        });

        return convertView;
    }
}
