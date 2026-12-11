
package com.week1.gmiprospect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {

    private Button btnCall, btnEmail, btnMap;
    private Button btnEnquiry, btnWebsite, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        // Connect buttons to XML
        btnCall = findViewById(R.id.btnCall);
        btnEmail = findViewById(R.id.btnEmail);
        btnMap = findViewById(R.id.btnMap);
        btnEnquiry = findViewById(R.id.btnEnquiry);
        btnWebsite = findViewById(R.id.btnWebsite);
        btnBack = findViewById(R.id.btnBack);

        // CALL GMI
        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:+60389219000")
            );
            openIntent(intent);
        });

        // EMAIL GMI
        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Intent.ACTION_SENDTO
            );

            intent.setData(
                    Uri.parse("mailto:marketing@gmi.edu.my")
            );

            intent.putExtra(
                    Intent.EXTRA_SUBJECT,
                    "GMI Prospect Application Enquiry"
            );

            openIntent(intent);
        });

        // VIEW GMI LOCATION
        btnMap.setOnClickListener(v -> {

            String address =
                    "German-Malaysian Institute, " +
                            "Jalan Ilmiah, Taman Universiti, " +
                            "43000 Kajang, Selangor, Malaysia";

            Uri location = Uri.parse(
                    "geo:0,0?q=" + Uri.encode(address)
            );

            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    location
            );

            // Open map in browser if no map app is available
            if (intent.resolveActivity(getPackageManager()) == null) {
                intent = new Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(
                                "https://www.google.com/maps/search/?api=1&query="
                                        + Uri.encode(address)
                        )
                );
            }

            openIntent(intent);
        });

        // OFFICIAL GMI WEBSITE
        btnWebsite.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.gmi.edu.my/")
            );

            openIntent(intent);
        });

        // ENQUIRY AND FEEDBACK
        btnEnquiry.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Intent.ACTION_SENDTO
            );

            intent.setData(
                    Uri.parse("mailto:marketing@gmi.edu.my")
            );

            intent.putExtra(
                    Intent.EXTRA_SUBJECT,
                    "Enquiry and Feedback - GMI Prospect App"
            );

            intent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Name:\n\n" +
                            "Email:\n\n" +
                            "Subject:\n\n" +
                            "Message:\n\n"
            );

            openIntent(intent);
        });

        // BACK BUTTON
        btnBack.setOnClickListener(v -> finish());
    }

    // Open external applications safely
    private void openIntent(Intent intent) {
        try {
            startActivity(intent);
        } catch (android.content.ActivityNotFoundException e) {
            Toast.makeText(
                    this,
                    "No compatible application found",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}
