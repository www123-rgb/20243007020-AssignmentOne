package com.example.assignmentone;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Shows the title, the icon and the long description of one CampusLife topic.
 * The topic is chosen by the index that MainActivity passes through the Intent.
 */
public class DetailActivity extends AppCompatActivity {

    /** Index into the three arrays in values/array.xml. */
    public static final String EXTRA_TOPIC_INDEX = "com.example.assignmentone.TOPIC_INDEX";

    /** Label of the tapped button, used for the heading of the page. */
    public static final String EXTRA_TOPIC_NAME = "com.example.assignmentone.TOPIC_NAME";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // The heading already shows which topic was chosen; the body still holds
        // the placeholder text until the arrays are wired up in Part H.
        TextView topicView = findViewById(R.id.tvDetailTopic);
        topicView.setText(getIntent().getStringExtra(EXTRA_TOPIC_NAME));
    }
}
