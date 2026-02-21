package com.jamielewis.jubamanagementandcatering;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;

public class EventManager extends AppCompatActivity {

    EditText txtEventName, txtDateTime, txtVenue, txtCapacity, txtOrganizer;
    Spinner spnCategory;
    Button btnSave;
    LocalDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_manager);

        txtEventName = findViewById(R.id.txtEventName);
        txtDateTime = findViewById(R.id.txtDateTime);
        txtVenue = findViewById(R.id.txtVenue);
        txtCapacity = findViewById(R.id.txtCapacity);
        txtOrganizer = findViewById(R.id.txtOrganizer);
        spnCategory = findViewById(R.id.spnCategory);
        btnSave = findViewById(R.id.btnSave);

        dbHelper = new LocalDatabaseHelper(this);

        String[] categories = {"Cultural", "Sports", "Educational", "Community Service"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnCategory.setAdapter(adapter);

        btnSave.setOnClickListener(v -> {
            String name = txtEventName.getText().toString();
            String category = spnCategory.getSelectedItem().toString();
            String date = txtDateTime.getText().toString();
            String venue = txtVenue.getText().toString();
            int capacity = Integer.parseInt(txtCapacity.getText().toString());
            String organizer = txtOrganizer.getText().toString();

            boolean inserted = dbHelper.addEvent(name, category, date, venue, capacity, organizer);

            if (inserted) {
                Toast.makeText(this, "Event saved successfully!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(EventManager.this, MainActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.fade_out);
                finish();
            } else {
                Toast.makeText(this, "Error saving event.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
