package com.example.homework02advsajasrour;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class SettingsActivity extends BaseActivity {

    RadioGroup rg_language, rg_size;
    TextView tv_preview;
    ImageView btn_back;
    SharedPreferences sharedPreferences;
    String language, text_size;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        rg_language = findViewById(R.id.rgLanguage);
        rg_size = findViewById(R.id.rgSize);
        tv_preview = findViewById(R.id.tvPreview);
        btn_back = findViewById(R.id.btnBack);
        sharedPreferences = getSharedPreferences("Settings", MODE_PRIVATE);
        language = sharedPreferences.getString("language", "en");
        text_size = sharedPreferences.getString("text_size", "medium");


        if (language.equals("ar")) {
            rg_language.check(R.id.rbArabic);
        } else {
            rg_language.check(R.id.rbEnglish);
        }

        if (text_size.equals("small")) {
            rg_size.check(R.id.rbSmall);
        } else if (text_size.equals("large")) {
            rg_size.check(R.id.rbLarge);
        } else {
            rg_size.check(R.id.rbMedium);
        }

        change_preview_size();


        rg_language.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rbArabic) {
                    language = "ar";
                } else {
                    language = "en";
                }
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("language", language);
                editor.apply();
                Toast.makeText(SettingsActivity.this, R.string.saved_message, Toast.LENGTH_SHORT).show();
                recreate();
            }
        });


        rg_size.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rbSmall) {
                    text_size = "small";
                } else if (checkedId == R.id.rbLarge) {
                    text_size = "large";
                } else {
                    text_size = "medium";
                }
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("text_size", text_size);
                editor.apply();
                change_preview_size();
                Toast.makeText(SettingsActivity.this, R.string.saved_message, Toast.LENGTH_SHORT).show();
            }
        });

        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    void change_preview_size() {
        if (text_size.equals("small")) {
            tv_preview.setTextSize(14);
        } else if (text_size.equals("large")) {
            tv_preview.setTextSize(24);
        } else {
            tv_preview.setTextSize(18);
        }
    }
}