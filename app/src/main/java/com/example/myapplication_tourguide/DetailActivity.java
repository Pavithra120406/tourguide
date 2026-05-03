package com.example.myapplication_tourguide;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Place place = (Place) getIntent().getSerializableExtra("place");
        if (place != null) {
            TextView name = findViewById(R.id.detailName);
            TextView desc = findViewById(R.id.detailDescription);
            name.setText(place.getName());
            desc.setText(place.getDescription());
        }
    }
}
