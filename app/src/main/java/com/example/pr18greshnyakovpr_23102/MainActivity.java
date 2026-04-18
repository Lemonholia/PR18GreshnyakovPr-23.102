package com.example.pr18greshnyakovpr_23102;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(16, 16, 16, 16);

        String[] titles = {
                getString(R.string.btn_48), getString(R.string.btn_49),
                getString(R.string.btn_50), getString(R.string.btn_51),
                getString(R.string.btn_52), getString(R.string.btn_53),
                getString(R.string.btn_54)
        };
        Class<?>[] activities = {
                Adapter48Activity.class, Adapter49Activity.class,
                Adapter50Activity.class, Adapter51Activity.class,
                Adapter52Activity.class, Adapter53Activity.class,
                Adapter54Activity.class
        };

        for (int i = 0; i < titles.length; i++) {
            Button btn = new Button(this);
            btn.setText(titles[i]);
            final Class<?> cls = activities[i];
            btn.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, cls)));
            layout.addView(btn);
        }
        setContentView(layout);
    }
}