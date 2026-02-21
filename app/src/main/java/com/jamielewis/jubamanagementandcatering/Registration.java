package com.jamielewis.jubamanagementandcatering;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;

public class Registration extends AppCompatActivity {

    EditText txtParticipantName, txtEmail, txtPhone;
    TextView txtEventTitle;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        txtParticipantName = findViewById(R.id.txtParticipantName);
        txtEmail = findViewById(R.id.txtEmail);
        txtPhone = findViewById(R.id.txtPhone);
        txtEventTitle = findViewById(R.id.txtEventTitle);
        btnRegister = findViewById(R.id.btnRegister);

        String selectedEvent = getIntent().getStringExtra("selectedEvent");
        txtEventTitle.setText("Register for: " + selectedEvent);

        btnRegister.setOnClickListener(v -> {
            String name = txtParticipantName.getText().toString();
            Toast.makeText(this, name + " registered for " + selectedEvent, Toast.LENGTH_SHORT).show();
            startActivity(new Intent(Registration.this, MainActivity.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.fade_out);
            finish();
        });
    }
}
