package com.example.pratica3;

import android.app.ListActivity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;

public class Report extends ListActivity {
    private DatabaseHelper dbHelper;
    private ArrayList<String> logList;
    private ArrayList<String> coordsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dbHelper = new DatabaseHelper(this);
        loadLogs();
    }

    private void loadLogs() {
        logList = new ArrayList<>();
        coordsList = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT msg, ts, lat, lng FROM Logs ORDER BY ts DESC", null);

        while (cursor.moveToNext()) {
            logList.add(cursor.getString(0) + " - " + cursor.getString(1));
            coordsList.add("Lat: " + cursor.getDouble(2) + " \nLng: " + cursor.getDouble(3));
        }
        cursor.close();
        setListAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, logList));
    }

    @Override
    protected void onListItemClick(ListView l, View v, int position, long id) {
        Toast.makeText(this, coordsList.get(position), Toast.LENGTH_SHORT).show();
    }
}