package com.jamielewis.jubamanagementandcatering;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    GridView eventGrid;
    Button btnAddEvent;
    LocalDatabaseHelper dbHelper;
    ArrayList<String> eventList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        eventGrid = findViewById(R.id.eventGrid);
        btnAddEvent = findViewById(R.id.btnAddEvent);

        dbHelper = new LocalDatabaseHelper(this);
        eventList = new ArrayList<>();

        loadEvents();

        adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, eventList) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView view = (TextView) super.getView(position, convertView, parent);
                view.setTextColor(getResources().getColor(android.R.color.black));
                view.setTextSize(16);
                view.setPadding(25, 25, 25, 25);
                return view;
            }
        };


        eventGrid.setAdapter(adapter);

        btnAddEvent.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EventManager.class);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.fade_out);
        });

        eventGrid.setOnItemClickListener((parent, view, position, id) -> {
            String selectedEvent = eventList.get(position);
            if (selectedEvent.startsWith("No events")) return;

            Intent intent = new Intent(MainActivity.this, Registration.class);
            intent.putExtra("selectedEvent", selectedEvent);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.fade_out);
        });
    }

    private void loadEvents() {
        eventList.clear();
        Cursor cursor = dbHelper.getAllEvents();

        if (cursor.getCount() == 0) {
            eventList.add("No events available. Please add one.");
        } else {
            while (cursor.moveToNext()) {
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                String dateTime = cursor.getString(cursor.getColumnIndexOrThrow("date_time"));
                String venue = cursor.getString(cursor.getColumnIndexOrThrow("venue"));
                String capacity = cursor.getString(cursor.getColumnIndexOrThrow("capacity"));
                String organizer = cursor.getString(cursor.getColumnIndexOrThrow("organizer"));

                String details =
                        "📅 " + name + " (" + category + ")\n" +
                                "🕒 " + dateTime + "\n" +
                                "📍 " + venue + "\n" +
                                "👥 Capacity: " + capacity + "\n" +
                                "👤 Organizer: " + organizer;

                eventList.add(details);
            }
        }
        cursor.close();
    }
}

