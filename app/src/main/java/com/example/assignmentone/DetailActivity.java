package com.example.assignmentone;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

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

        String[] titles = getResources().getStringArray(R.array.string_array_titles);
        String[] contents = getResources().getStringArray(R.array.string_array_content);
        String[] images = getResources().getStringArray(R.array.string_array_images);

        int index = getIntent().getIntExtra(EXTRA_TOPIC_INDEX, 0);

        // Every array has one entry per topic, so the same index fetches the title,
        // the body text and the icon of the topic that was tapped.
        TextView titleView = findViewById(R.id.tvDetailTitle);
        titleView.setText(titles[index]);

        TextView contentView = findViewById(R.id.tvDetailContent);
        contentView.setText(contents[index]);

        String imageName = images[index].trim();
        int imageId = getResources().getIdentifier(imageName, "drawable", getPackageName());
        ImageView iconView = findViewById(R.id.ivDetailIcon);
        iconView.setImageResource(imageId);

        TextView topicView = findViewById(R.id.tvDetailTopic);
        topicView.setText(getIntent().getStringExtra(EXTRA_TOPIC_NAME));
        topicView.setTextColor(ContextCompat.getColor(this, android.R.color.white));
    }
}
