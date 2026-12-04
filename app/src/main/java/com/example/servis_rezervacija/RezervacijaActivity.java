package com.example.servis_rezervacija;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Locale;

public class RezervacijaActivity extends AppCompatActivity {

    private TextView tvSelectedDevice;
    private EditText etName, etEmail, etPhone, etProblem;
    private Spinner spinnerServiceType;
    private Button btnSelectDate, btnSelectTime, btnConfirmReservation;
    private RadioGroup rgContactMethod;

    private String selectedDevice = "";
    private String selectedServiceType = "";
    private String selectedDate = "";
    private String selectedTime = "";
    private String selectedContactMethod = "";

    private final Calendar appointmentCalendar = Calendar.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rezervacija);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnConfirmReservation).getRootView(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get device type from Intent
        if (getIntent() != null && getIntent().hasExtra(MainActivity.EXTRA_DEVICE_TYPE)) {
            selectedDevice = getIntent().getStringExtra(MainActivity.EXTRA_DEVICE_TYPE);
        } else {
            selectedDevice = getString(R.string.device_computer);
        }

        tvSelectedDevice = findViewById(R.id.tvSelectedDevice);
        tvSelectedDevice.setText(getString(R.string.selected_device_label, selectedDevice));

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etProblem = findViewById(R.id.etProblem);
        spinnerServiceType = findViewById(R.id.spinnerServiceType);
        btnSelectDate = findViewById(R.id.btnSelectDate);
        btnSelectTime = findViewById(R.id.btnSelectTime);
        rgContactMethod = findViewById(R.id.rgContactMethod);
        btnConfirmReservation = findViewById(R.id.btnConfirmReservation);

        // Setup Spinner for Service Type
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.service_types,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerServiceType.setAdapter(adapter);
        spinnerServiceType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedServiceType = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedServiceType = "";
            }
        });

        // Setup Date Picker
        btnSelectDate.setOnClickListener(v -> {
            Calendar now = Calendar.getInstance();
            int year = now.get(Calendar.YEAR);
            int month = now.get(Calendar.MONTH);
            int day = now.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    RezervacijaActivity.this,
                    (view, year1, month1, dayOfMonth) -> {
                        appointmentCalendar.set(Calendar.YEAR, year1);
                        appointmentCalendar.set(Calendar.MONTH, month1);
                        appointmentCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                        selectedDate = String.format(Locale.getDefault(), "%02d.%02d.%d", dayOfMonth, (month1 + 1), year1);
                        btnSelectDate.setText(selectedDate);
                    },
                    year, month, day
            );
            // Minimum date today
            datePickerDialog.getDatePicker().setMinDate(now.getTimeInMillis());
            datePickerDialog.show();
        });

        // Setup Time Picker
        btnSelectTime.setOnClickListener(v -> {
            Calendar now = Calendar.getInstance();
            int hour = now.get(Calendar.HOUR_OF_DAY);
            int minute = now.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    RezervacijaActivity.this,
                    (view, hourOfDay, minute1) -> {
                        appointmentCalendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                        appointmentCalendar.set(Calendar.MINUTE, minute1);
                        selectedTime = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute1);
                        btnSelectTime.setText(selectedTime);
                    },
                    hour, minute, true
            );
            timePickerDialog.show();
        });

        // Setup RadioGroup for Contact Method
        rgContactMethod.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton rb = findViewById(checkedId);
            if (rb != null) {
                selectedContactMethod = rb.getText().toString();
                Toast.makeText(RezervacijaActivity.this, getString(R.string.toast_contact_changed, selectedContactMethod), Toast.LENGTH_SHORT).show();
            }
        });

        // Setup Confirm Reservation Button
        btnConfirmReservation.setOnClickListener(v -> validateAndShowSummary());
    }

    private void validateAndShowSummary() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String problem = etProblem.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError(getString(R.string.error_empty_fields));
            etName.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            etEmail.setError(getString(R.string.error_empty_fields));
            etEmail.requestFocus();
            return;
        }

        if (phone.isEmpty()) {
            etPhone.setError(getString(R.string.error_empty_fields));
            etPhone.requestFocus();
            return;
        }

        if (problem.isEmpty()) {
            etProblem.setError(getString(R.string.error_empty_fields));
            etProblem.requestFocus();
            return;
        }

        if (selectedDate.isEmpty() || selectedTime.isEmpty()) {
            Toast.makeText(this, R.string.error_date_time, Toast.LENGTH_SHORT).show();
            return;
        }

        // Check if date is in the past
        Calendar now = Calendar.getInstance();
        if (appointmentCalendar.before(now) && !isSameMinute(appointmentCalendar, now)) {
            Toast.makeText(this, R.string.error_date_past, Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedContactMethod.isEmpty()) {
            Toast.makeText(this, R.string.error_contact_method, Toast.LENGTH_SHORT).show();
            return;
        }

        // Show Confirmation AlertDialog
        String summaryMessage = getString(
                R.string.dialog_message,
                selectedDevice,
                selectedServiceType,
                name,
                email,
                phone,
                problem,
                selectedDate,
                selectedTime,
                selectedContactMethod
        );

        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_title)
                .setMessage(summaryMessage)
                .setPositiveButton(R.string.dialog_confirm, (dialog, which) -> {
                    Toast.makeText(RezervacijaActivity.this, R.string.toast_success, Toast.LENGTH_LONG).show();
                    finish();
                })
                .setNegativeButton(R.string.dialog_cancel, (dialog, which) -> dialog.dismiss())
                .show();
    }

    private boolean isSameMinute(Calendar c1, Calendar c2) {
        return c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR) &&
                c1.get(Calendar.DAY_OF_YEAR) == c2.get(Calendar.DAY_OF_YEAR) &&
                c1.get(Calendar.HOUR_OF_DAY) == c2.get(Calendar.HOUR_OF_DAY) &&
                c1.get(Calendar.MINUTE) == c2.get(Calendar.MINUTE);
    }
}
