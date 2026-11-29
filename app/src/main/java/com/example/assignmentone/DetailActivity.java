package com.example.assignmentone;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * DetailActivity displays category information loaded from resource arrays.
 * Uses itemId passed from MainActivity to index content, no if‑switch statements.
 */
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Enable edge‑to‑edge display
        EdgeToEdge.enable(this);
        // Inflate detail page layout
        setContentView(R.layout.activity_detail);

        // Adjust view padding to avoid overlap with system status / navigation bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Retrieve passed category index, fallback to -1
        int itemId = getIntent().getIntExtra(MainActivity.EXTRA_ITEM_ID, -1);
        // Guard clause: exit if received index is out of valid range
        if(itemId < 0 || itemId > 3) return;

        // Short banner heading string resource ids: Facilities, Events, Clubs, Support
        int[] headingRes = {
                R.string.facilities,
                R.string.events,
                R.string.clubs,
                R.string.support
        };

        // Load resource arrays for long title, body content and drawable image names
        String[] titleArr = getResources().getStringArray(R.array.string_array_titles);
        String[] contentArr = getResources().getStringArray(R.array.string_array_content);
        String[] imageArr = getResources().getStringArray(R.array.string_array_images);

        // Fetch corresponding data using itemId as array index
        String longTitle = titleArr[itemId];
        String content = contentArr[itemId];
        String imgRawName = imageArr[itemId];
        // Trim whitespace to prevent drawable lookup failure
        String imgName = imgRawName.trim();

        // Bind layout UI elements
        ImageView detailIcon = findViewById(R.id.detail_icon);
        TextView detailHeading = findViewById(R.id.detail_heading);
        TextView detailSubTitle = findViewById(R.id.detail_sub_title);
        TextView detailContent = findViewById(R.id.detail_content);

        // Set banner short heading, subtitle and body text
        detailHeading.setText(headingRes[itemId]);
        detailSubTitle.setText(longTitle);
        detailContent.setText(content);

        // Resolve drawable resource id by string name and set icon
        int drawableId = getResources().getIdentifier(imgName, "drawable", getPackageName());
        detailIcon.setImageResource(drawableId);
    }
}
