package com.example.zappy;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class CustomAdapter extends ArrayAdapter<String> {

    private final Context context;
    private final String[] words;
    private final int[] images;

    public CustomAdapter(Context context, String[] words, int[] images) {
        super(context, R.layout.row_item, words);
        this.context = context;
        this.words = words;
        this.images = images;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View rowView = inflater.inflate(R.layout.row_item, parent, false);

        TextView textView = rowView.findViewById(R.id.itemText);
        ImageView imageView = rowView.findViewById(R.id.itemImage);

        textView.setText(words[position]);
        imageView.setImageResource(images[position]);

        return rowView;
    }
}
