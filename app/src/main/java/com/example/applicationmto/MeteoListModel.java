package com.example.applicationmto;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MeteoListModel extends ArrayAdapter<MeteoItem> {

    private List<MeteoItem> listItems;
    private int resource;

    public static Map<String, Integer> images = new HashMap<>();
    static {
        images.put("Clear", R.drawable.clear);
        images.put("Clouds", R.drawable.clouds);
        images.put("Rain", R.drawable.rain);
        images.put("Thunderstorm", R.drawable.thunderstormspng);
    }

    public MeteoListModel(@NonNull Context context, int resource, List<MeteoItem> data) {
        super(context, resource, data);
        this.listItems = data;
        this.resource = resource;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View listItem = convertView;
        if (listItem == null) {
            listItem = LayoutInflater.from(getContext()).inflate(resource, parent, false);
        }

        ImageView imageView = listItem.findViewById(R.id.imageView);
        TextView textViewTempMax = listItem.findViewById(R.id.textViewTempMAX);
        TextView textViewTempMin = listItem.findViewById(R.id.textViewTempMin);
        TextView textViewPression = listItem.findViewById(R.id.textViewPression);
        TextView textViewHumidite = listItem.findViewById(R.id.textViewHumidite);
        TextView textViewDate = listItem.findViewById(R.id.textViewDate);

        String key = listItems.get(position).image;
        if (key != null && images.containsKey(key)) {
            imageView.setImageResource(images.get(key));
        }

        textViewTempMax.setText(listItems.get(position).tempMax + " °C");
        textViewTempMin.setText(listItems.get(position).tempMin + " °C");
        textViewPression.setText(listItems.get(position).pression + " hPa");
        textViewHumidite.setText(listItems.get(position).humidite + " %");
        textViewDate.setText(listItems.get(position).date);

        return listItem;
    }
}