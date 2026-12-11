package com.example.gmiprospect;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Spinner spProgram;
    private Spinner spQualification;

    private LinearLayout subjectContainer;

    private Button btnAddSubject;
    private Button btnCheck;
    private Button btnBack;
    private Button btnApply;

    private EditText etCGPA;
    private TextView tvResult;

    // Store the subject layouts
    private ArrayList<LinearLayout> subjectList =
            new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Connect XML components
        spProgram = findViewById(R.id.spProgram);
        spQualification = findViewById(R.id.spQualification);

        subjectContainer = findViewById(R.id.subjectContainer);

        btnAddSubject = findViewById(R.id.btnAddSubject);
        btnCheck = findViewById(R.id.btnCheck);
        btnBack = findViewById(R.id.btnBack);
        btnApply = findViewById(R.id.btnApply);

        etCGPA = findViewById(R.id.etCGPA);
        tvResult = findViewById(R.id.tvResult);

        // Add first subject automatically
        addSubject();

        // Add another subject
        btnAddSubject.setOnClickListener(v -> {

            addSubject();

        });

        // Check eligibility
        btnCheck.setOnClickListener(v -> {

            checkEligibility();

        });

        // Back button
        btnBack.setOnClickListener(v -> {

            finish();

        });

        // Apply Online button
        btnApply.setOnClickListener(v -> {

            Toast.makeText(
                    MainActivity.this,
                    "Application page coming soon.",
                    Toast.LENGTH_SHORT
            ).show();

        });
    }


    // =====================================================
    // ADD SUBJECT
    // =====================================================

    private void addSubject() {

        // Main layout for one subject
        LinearLayout subjectLayout =
                new LinearLayout(this);

        subjectLayout.setOrientation(
                LinearLayout.VERTICAL
        );

        subjectLayout.setPadding(
                0,
                10,
                0,
                20
        );


        // -----------------------------
        // Subject number
        // -----------------------------

        TextView subjectTitle =
                new TextView(this);

        subjectTitle.setText(
                "Subject " + (subjectList.size() + 1)
        );

        subjectTitle.setTextSize(18);

        subjectTitle.setTextColor(
                Color.BLACK
        );

        subjectTitle.setTypeface(
                null,
                android.graphics.Typeface.BOLD
        );


        // -----------------------------
        // Subject name
        // -----------------------------

        EditText subjectName =
                new EditText(this);

        subjectName.setHint(
                "Enter subject name"
        );

        subjectName.setTextSize(16);

        subjectName.setSingleLine(true);


        // -----------------------------
        // Grade title
        // -----------------------------

        TextView gradeTitle =
                new TextView(this);

        gradeTitle.setText("Select Grade");

        gradeTitle.setTextSize(16);

        gradeTitle.setTypeface(
                null,
                android.graphics.Typeface.BOLD
        );


        // -----------------------------
        // RadioGroup
        // -----------------------------

        RadioGroup gradeGroup =
                new RadioGroup(this);

        gradeGroup.setOrientation(
                RadioGroup.VERTICAL
        );


        // Grades
        String[] grades = {
                "A+",
                "A",
                "A-",
                "B+",
                "B",
                "C+",
                "C",
                "D",
                "E",
                "F"
        };


        // Create RadioButtons
        for (String grade : grades) {

            RadioButton radioButton =
                    new RadioButton(this);

            radioButton.setText(grade);

            radioButton.setTextSize(16);

            radioButton.setPadding(
                    0,
                    5,
                    0,
                    5
            );

            gradeGroup.addView(
                    radioButton
            );
        }


        // -----------------------------
        // Add everything
        // -----------------------------

        subjectLayout.addView(
                subjectTitle
        );

        subjectLayout.addView(
                subjectName
        );

        subjectLayout.addView(
                gradeTitle
        );

        subjectLayout.addView(
                gradeGroup
        );


        // Add subject layout to container
        subjectContainer.addView(
                subjectLayout
        );


        // Save subject layout
        subjectList.add(
                subjectLayout
        );
    }


    // =====================================================
    // CHECK ELIGIBILITY
    // =====================================================

    private void checkEligibility() {

        ArrayList<String> grades =
                new ArrayList<>();

        int subjectCount =
                subjectList.size();

        int completedSubjects = 0;


        // Check every subject
        for (LinearLayout subjectLayout :
                subjectList) {

            // Subject name is the second view
            EditText subjectName =
                    (EditText) subjectLayout.getChildAt(1);

            // RadioGroup is the fourth view
            RadioGroup gradeGroup =
                    (RadioGroup) subjectLayout.getChildAt(3);


            String subject =
                    subjectName.getText()
                            .toString()
                            .trim();


            // Check subject name
            if (subject.isEmpty()) {

                Toast.makeText(
                        this,
                        "Please enter a subject name.",
                        Toast.LENGTH_SHORT
                ).show();

                subjectName.requestFocus();

                return;
            }


            // Check selected grade
            int selectedId =
                    gradeGroup.getCheckedRadioButtonId();


            if (selectedId == -1) {

                Toast.makeText(
                        this,
                        "Please select a grade for "
                                + subject,
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }


            RadioButton selectedGrade =
                    findViewById(selectedId);


            String grade =
                    selectedGrade
                            .getText()
                            .toString();


            grades.add(grade);

            completedSubjects++;
        }


        // No subjects
        if (completedSubjects == 0) {

            Toast.makeText(
                    this,
                    "Please add at least one subject.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }


        // Convert ArrayList to String array
        String[] gradeArray =
                grades.toArray(
                        new String[0]
                );


        // Minimum number of subjects
        int minimumSubjects = 3;


        // Use EligibilityChecker
        boolean gradeEligible =
                EligibilityChecker.checkGrades(
                        gradeArray,
                        minimumSubjects
                );


        boolean minimumC =
                EligibilityChecker.checkMinimumC(
                        gradeArray
                );


        // Display result
        if (gradeEligible && minimumC) {

            tvResult.setText(
                    "ELIGIBLE\n\n" +
                            "You have met the minimum grade " +
                            "requirements."
            );

            tvResult.setTextColor(
                    Color.rgb(0, 128, 0)
            );

            btnApply.setVisibility(
                    View.VISIBLE
            );

        } else {

            tvResult.setText(
                    "NOT ELIGIBLE\n\n" +
                            "You have not met the minimum " +
                            "grade requirements."
            );

            tvResult.setTextColor(
                    Color.RED
            );

            btnApply.setVisibility(
                    View.GONE
            );
        }
    }
}