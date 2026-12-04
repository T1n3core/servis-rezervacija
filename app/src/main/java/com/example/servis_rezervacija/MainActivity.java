package com.example.servis_rezervacija;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_DEVICE_TYPE = "EXTRA_DEVICE_TYPE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialCardView cardComputer = findViewById(R.id.cardComputer);
        MaterialCardView cardPhone = findViewById(R.id.cardPhone);
        MaterialCardView cardPrinter = findViewById(R.id.cardPrinter);

        cardComputer.setOnClickListener(v -> launchReservation(getString(R.string.device_computer)));
        cardPhone.setOnClickListener(v -> launchReservation(getString(R.string.device_phone)));
        cardPrinter.setOnClickListener(v -> launchReservation(getString(R.string.device_printer)));
    }

    private void launchReservation(String deviceType) {
        Intent intent = new Intent(MainActivity.this, RezervacijaActivity.class);
        intent.putExtra(EXTRA_DEVICE_TYPE, deviceType);
        startActivity(intent);
    }
}
