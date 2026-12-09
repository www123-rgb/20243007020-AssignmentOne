package com.example.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Home screen of CampusLife: a banner and four image buttons that open the
 * detail page for Facilities, Events, Clubs or Support.
 */
public class MainActivity extends AppCompatActivity {

    /** Resource ids of the four buttons, in the same order as arrays.xml. */
    private static final int[] BUTTON_IDS = {
            R.id.btnFacilities,
            R.id.btnEvents,
            R.id.btnClubs,
            R.id.btnSupport
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // One listener for all four buttons. The tag of each button in the XML
        // layout is its index into the arrays, so no if/switch is needed here.
        View.OnClickListener listener = view -> openDetail(view);

        for (int id : BUTTON_IDS) {
            findViewById(id).setOnClickListener(listener);
        }
    }

    /**
     * Starts the detail screen for whichever button was tapped.
     *
     * @param view the ImageButton that was clicked
     */
    private void openDetail(View view) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC_INDEX, Integer.parseInt(view.getTag().toString()));
        intent.putExtra(DetailActivity.EXTRA_TOPIC_NAME, view.getContentDescription().toString());
        startActivity(intent);
    }
}
