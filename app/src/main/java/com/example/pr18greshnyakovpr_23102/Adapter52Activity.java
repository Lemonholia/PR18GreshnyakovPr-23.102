package com.example.pr18greshnyakovpr_23102;

import android.app.Activity;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.Toast;

public class Adapter52Activity extends Activity {

    ListView lvData;
    DB52 db;
    Cursor cursor;
    SimpleCursorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_52);

        try {
            db = new DB52(this);
            db.open();

            cursor = db.getAllData();

            if (cursor == null) {
                Toast.makeText(this, "Не удалось открыть базу данных", Toast.LENGTH_LONG).show();
                return;
            }

            String[] from = {DB52.COLUMN_IMG, DB52.COLUMN_TXT};
            int[] to = {R.id.ivImg, R.id.tvText};

            adapter = new SimpleCursorAdapter(this, R.layout.item_52, cursor, from, to, 0);

            lvData = findViewById(R.id.lvData);
            if (lvData == null) {
                Toast.makeText(this, "ListView lvData не найден в activity_52.xml", Toast.LENGTH_LONG).show();
                return;
            }

            lvData.setAdapter(adapter);

            Toast.makeText(this, "Задание 6 загружено!\nЗаписей в базе: " + cursor.getCount(), Toast.LENGTH_LONG).show();

        } catch (Exception e) {
            Toast.makeText(this, "Ошибка:\n" + e.getClass().getSimpleName() + "\n" + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    // Кнопка "Добавить запись"
    public void onButtonClick(View v) {
        try {
            if (db != null && cursor != null) {
                db.addRec("sometext " + (cursor.getCount() + 1), R.mipmap.ic_launcher);
                cursor.requery();
                Toast.makeText(this, "Запись добавлена", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Не удалось добавить запись", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (db != null) db.close();
    }
}