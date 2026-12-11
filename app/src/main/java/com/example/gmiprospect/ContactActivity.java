package com.example.gmiprospect;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {

    EditText etName, etEmail, etMessage;

    Button btnSend, btnCall, btnMap, btnContactBack;

    private final String GMI_EMAIL = "marketing@gmi.edu.my";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etMessage = findViewById(R.id.etMessage);

        btnSend = findViewById(R.id.btnSend);
        btnCall = findViewById(R.id.btnCall);
        btnMap = findViewById(R.id.btnMap);
        btnContactBack = findViewById(R.id.btnContactBack);

        btnCall.setOnClickListener(v -> {
            Intent call = new Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:+60389219000")
            );
            startActivity(call);
        });

        btnMap.setOnClickListener(v -> {
            String location =
                "German-Malaysian Institute, Jalan Ilmiah, " +
                "Taman Universiti, 43000 Kajang, Selangor";

            Uri mapUri = Uri.parse(
                "geo:0,0?q=" + Uri.encode(location)
            );

            Intent map = new Intent(
                Intent.ACTION_VIEW, mapUri
            );

            startActivity(map);
        });

        btnSend.setOnClickListener(v -> sendEnquiry());

        btnContactBack.setOnClickListener(v -> finish());
    }

    private void sendEnquiry() {

        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String message = etMessage.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty() || message.isEmpty()) {
            Toast.makeText(this,
                "Please complete all fields.",
                Toast.LENGTH_SHORT).show();
            return;
        }

        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);

        emailIntent.setData(Uri.parse("mailto:"));
        emailIntent.putExtra(
            Intent.EXTRA_EMAIL,
            new String[]{GMI_EMAIL}
        );
        emailIntent.putExtra(
            Intent.EXTRA_SUBJECT,
            "GMI Prospect Enquiry"
        );
        emailIntent.putExtra(
            Intent.EXTRA_TEXT,
            "Name: " + name +
            "\nEmail: " + email +
            "\n\nEnquiry:\n" + message
        );

        startActivity(Intent.createChooser(
            emailIntent,
            "Send Enquiry"
        ));
    }
}
