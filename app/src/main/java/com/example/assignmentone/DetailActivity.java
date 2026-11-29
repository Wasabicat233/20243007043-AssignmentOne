package com.example.assignmentone;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        int itemId = getIntent().getIntExtra(MainActivity.EXTRA_ITEM_ID, -1);
        if(itemId < 0 || itemId > 3) return;

        int[] headingRes = {
                R.string.facilities,
                R.string.events,
                R.string.clubs,
                R.string.support
        };

        String[] titleArr = getResources().getStringArray(R.array.string_array_titles);
        String[] contentArr = getResources().getStringArray(R.array.string_array_content);
        String[] imageArr = getResources().getStringArray(R.array.string_array_images);

        String longTitle = titleArr[itemId];
        String content = contentArr[itemId];
        String imgRawName = imageArr[itemId];
        String imgName = imgRawName.trim();

        ImageView detailIcon = findViewById(R.id.detail_icon);
        TextView detailHeading = findViewById(R.id.detail_heading);
        TextView detailSubTitle = findViewById(R.id.detail_sub_title);
        TextView detailContent = findViewById(R.id.detail_content);

        detailHeading.setText(headingRes[itemId]);

        detailSubTitle.setText(longTitle);
        detailContent.setText(content);

        int drawableId = getResources().getIdentifier(imgName, "drawable", getPackageName());
        detailIcon.setImageResource(drawableId);
    }
}
