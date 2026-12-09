package com.example.assignmentone;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Home screen of CampusLife: a banner and four image buttons for the four
 * student service areas.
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

        for (int id : BUTTON_IDS) {
            findViewById(id).setOnClickListener(this::onTopicClicked);
        }
    }

    /** Temporary handler used to check that each button is wired up. */
    private void onTopicClicked(View view) {
        String topic = view.getContentDescription().toString();
        Toast.makeText(this, topic + " clicked", Toast.LENGTH_SHORT).show();
    }
}
