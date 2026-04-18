package com.example.pr18greshnyakovpr_23102;

import android.app.Activity;
import android.database.Cursor;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;

public class Adapter52Activity extends Activity {

    private static final int CM_DELETE_ID = 1;

    ListView lvData;
    DB52 db;
    SimpleCursorAdapter scAdapter;
    Cursor cursor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_52);   // ← здесь activity_52

        db = new DB52(this);
        db.open();

        cursor = db.getAllData();
        startManagingCursor(cursor);

        String[] from = {DB52.COLUMN_IMG, DB52.COLUMN_TXT};
        int[] to = {R.id.ivImg, R.id.tvText};

        scAdapter = new SimpleCursorAdapter(this, R.layout.item_52, cursor, from, to);

        lvData = findViewById(R.id.lvData);     // ← должен существовать в activity_52.xml
        lvData.setAdapter(scAdapter);
        registerForContextMenu(lvData);
    }

    // Кнопка "Добавить запись"
    public void onButtonClick(View view) {
        db.addRec("sometext " + (cursor.getCount() + 1), R.mipmap.ic_launcher);
        cursor.requery();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.add(0, CM_DELETE_ID, 0, "Удалить запись");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        if (item.getItemId() == CM_DELETE_ID) {
            AdapterView.AdapterContextMenuInfo acmi = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
            db.delRec(acmi.id);
            cursor.requery();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        db.close();
    }
}