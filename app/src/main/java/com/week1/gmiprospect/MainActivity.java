
package com.week1.gmiprospect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnCourses, btnEligibility, btnAbout, btnContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Courses Button
        btnCourses = findViewById(R.id.btnCourses);

        btnCourses.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    CourseActivity.class
            );
            startActivity(intent);
        });

        // Eligibility Button
        btnEligibility = findViewById(R.id.btnEligibility);

        btnEligibility.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    EligibilityActivity.class
            );
            startActivity(intent);
        });

        // About Button
        btnAbout = findViewById(R.id.btnAbout);

        btnAbout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AboutActivity.class
            );
            startActivity(intent);
        });

        // Contact Button
        btnContact = findViewById(R.id.btnContact);

        btnContact.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ContactActivity.class
            );
            startActivity(intent);
        });
    }
}
