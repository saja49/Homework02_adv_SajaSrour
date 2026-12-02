package com.example.homework02advsajasrour;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends BaseActivity {

    TextView tv_title, tv_body, tv_chip1, tv_chip2, tv_chip3;
    ImageView btn_settings;
    SharedPreferences sharedPreferences;
    String language, text_size, language_now;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tv_title = findViewById(R.id.tvArticleTitle);
        tv_body = findViewById(R.id.tvArticleBody);
        tv_chip1 = findViewById(R.id.tvChip1);
        tv_chip2 = findViewById(R.id.tvChip2);
        tv_chip3 = findViewById(R.id.tvChip3);
        btn_settings = findViewById(R.id.btnSettings);
        sharedPreferences = getSharedPreferences("Settings", MODE_PRIVATE);


        language_now = sharedPreferences.getString("language", "en");

        btn_settings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, SettingsActivity.class);
                startActivity(i);
            }
        });
    }


    @Override
    protected void onResume() {
        super.onResume();
        language = sharedPreferences.getString("language", "en");
        text_size = sharedPreferences.getString("text_size", "medium");


        if (!language.equals(language_now)) {
            recreate();
            return;
        }

        change_text_size();
    }

    void change_text_size() {
        if (text_size.equals("small")) {
            tv_title.setTextSize(22);
            tv_body.setTextSize(14);
            tv_chip1.setTextSize(12);
            tv_chip2.setTextSize(12);
            tv_chip3.setTextSize(12);
        } else if (text_size.equals("large")) {
            tv_title.setTextSize(32);
            tv_body.setTextSize(24);
            tv_chip1.setTextSize(18);
            tv_chip2.setTextSize(18);
            tv_chip3.setTextSize(18);
        } else {
            tv_title.setTextSize(26);
            tv_body.setTextSize(18);
            tv_chip1.setTextSize(14);
            tv_chip2.setTextSize(14);
            tv_chip3.setTextSize(14);
        }
    }
}