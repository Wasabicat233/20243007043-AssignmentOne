package com.example.assignmentone;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Bundle;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast;

/**
 * MainActivity: Home screen with four navigation buttons.
 * Starts DetailActivity via explicit Intent and passes item‑id extra for content selection.
 */
public class MainActivity extends AppCompatActivity {

    // Key name for passing category index to DetailActivity
    public static final String EXTRA_ITEM_ID = "item_id";

    // Constant IDs for each category, used as array indexes in DetailActivity
    public static final int ID_FACILITIES = 0;
    public static final int ID_EVENTS = 1;
    public static final int ID_CLUBS = 2;
    public static final int ID_SUPPORT = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Allow both portrait and landscape screen orientations
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_FULL_USER);
        // Enable edge‑to‑window display
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        // Allow content to render around display cutout (notch) for Android P+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            WindowManager.LayoutParams lp = getWindow().getAttributes();
            lp.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
            getWindow().setAttributes(lp);
        }

        // Inflate main home layout
        setContentView(R.layout.activity_main);

        // Adjust root view padding to avoid overlapping status‑bar and navigation‑bar
        View rootLayout = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(rootLayout, (v, insets) -> {
            androidx.core.graphics.Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, systemBars.bottom);
            return insets;
        });
    }

    /**
     * Click handler for Facilities button.
     * Shows toast, launches DetailActivity with Facilities item id.
     */
    public void onFacilitiesClick(View view) {
        Toast.makeText(this, "Facilities clicked", Toast.LENGTH_SHORT).show();
        // PartG: explicit intent to open detail page
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(EXTRA_ITEM_ID, ID_FACILITIES);
        startActivity(intent);
    }

    /**
     * Click handler for Events button.
     * Shows toast, launches DetailActivity with Events item id.
     */
    public void onEventsClick(View view) {
        Toast.makeText(this, "Events clicked", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(EXTRA_ITEM_ID, ID_EVENTS);
        startActivity(intent);
    }

    /**
     * Click handler for Clubs button.
     * Shows toast, launches DetailActivity with Clubs item id.
     */
    public void onClubsClick(View view) {
        Toast.makeText(this, "Clubs clicked", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(EXTRA_ITEM_ID, ID_CLUBS);
        startActivity(intent);
    }

    /**
     * Click handler for Support button.
     * Shows toast, launches DetailActivity with Support item id.
     */
    public void onSupportClick(View view) {
        Toast.makeText(this, "Support clicked", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(EXTRA_ITEM_ID, ID_SUPPORT);
        startActivity(intent);
    }
}
