package com.example.pr18greshnyakovpr_23102;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.SimpleAdapter;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Adapter50Activity extends Activity {

    final String ATTRIBUTE_NAME_TEXT = "text";
    final String ATTRIBUTE_NAME_PB = "pb";
    final String ATTRIBUTE_NAME_LL = "ll";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_50);

        int[] load = {41, 48, 22, 35, 30, 67, 51, 88};

        ArrayList<Map<String, Object>> data = new ArrayList<>(load.length);
        for (int i = 0; i < load.length; i++) {
            Map<String, Object> m = new HashMap<>();
            m.put(ATTRIBUTE_NAME_TEXT, "Day " + (i + 1) + ". Load: " + load[i] + "%");
            m.put(ATTRIBUTE_NAME_PB, load[i]);
            m.put(ATTRIBUTE_NAME_LL, load[i]);
            data.add(m);
        }

        String[] from = {ATTRIBUTE_NAME_TEXT, ATTRIBUTE_NAME_PB, ATTRIBUTE_NAME_LL};
        int[] to = {R.id.tvLoad, R.id.pbLoad, R.id.llLoad};

        SimpleAdapter sAdapter = new SimpleAdapter(this, data, R.layout.item_50, from, to);
        sAdapter.setViewBinder(new MyViewBinder());

        ListView lvSimple = findViewById(R.id.lvSimple);
        lvSimple.setAdapter(sAdapter);
    }

    class MyViewBinder implements SimpleAdapter.ViewBinder {

        @Override
        public boolean setViewValue(View view, Object data, String textRepresentation) {
            int value = (Integer) data;

            if (view.getId() == R.id.llLoad) {
                // Устанавливаем цвет фона в зависимости от загрузки
                if (value < 40) {
                    view.setBackgroundColor(ContextCompat.getColor(Adapter50Activity.this, R.color.Green));
                } else if (value < 70) {
                    view.setBackgroundColor(ContextCompat.getColor(Adapter50Activity.this, R.color.Orange));
                } else {
                    view.setBackgroundColor(ContextCompat.getColor(Adapter50Activity.this, R.color.Red));
                }
                return true;

            } else if (view.getId() == R.id.pbLoad) {
                // Устанавливаем прогресс
                ((ProgressBar) view).setProgress(value);
                return true;
            }

            return false;
        }
    }
}