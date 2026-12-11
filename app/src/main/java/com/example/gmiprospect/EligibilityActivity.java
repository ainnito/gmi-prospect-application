package com.example.gmiprospect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EligibilityActivity extends AppCompatActivity {

    EditText bm, english, maths, addMaths, physics, chemistry;
    EditText otherSubjects;
    Spinner programme, applicantType, qualification;

    Button btnCheck;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility);

        bm = findViewById(R.id.etBM);
        english = findViewById(R.id.etEnglish);
        maths = findViewById(R.id.etMaths);
        addMaths = findViewById(R.id.etAddMaths);
        physics = findViewById(R.id.etPhysics);
        chemistry = findViewById(R.id.etChemistry);
        otherSubjects = findViewById(R.id.etOtherSubjects);

        programme = findViewById(R.id.spProgramme);
        applicantType = findViewById(R.id.spApplicant);
        qualification = findViewById(R.id.spQualification);

        btnCheck = findViewById(R.id.btnCheck);

        String[] programmes = {
            "Select Programme",
            "Diploma",
            "GAPP",
            "GUFP"
        };

        String[] applicants = {
            "Private Candidate",
            "Sponsored MARA Candidate"
        };

        String[] qualifications = {
            "SPM",
            "O-Level / IGCSE"
        };

        programme.setAdapter(new ArrayAdapter<>(
            this, android.R.layout.simple_spinner_dropdown_item,
            programmes));

        applicantType.setAdapter(new ArrayAdapter<>(
            this, android.R.layout.simple_spinner_dropdown_item,
            applicants));

        qualification.setAdapter(new ArrayAdapter<>(
            this, android.R.layout.simple_spinner_dropdown_item,
            qualifications));

        btnCheck.setOnClickListener(v -> checkEligibility());
    }

    private void checkEligibility() {

        String selected = programme.getSelectedItem().toString();

        if (selected.equals("Select Programme")) {
            Toast.makeText(this,
                "Please select a programme",
                Toast.LENGTH_SHORT).show();
            return;
        }

        if (selected.equals("Diploma")) {
            Toast.makeText(this,
                "Please check the official Diploma admission requirements.",
                Toast.LENGTH_LONG).show();

            openOfficialRequirements();
            return;
        }

        if (!validGrades()) {
            Toast.makeText(this,
                "Please enter valid grades in all required fields.",
                Toast.LENGTH_SHORT).show();
            return;
        }

        String result;

        if (selected.equals("GAPP")) {
            result = checkGAPP();
        } else {
            result = checkGUFP();
        }

        Intent intent = new Intent(
            EligibilityActivity.this,
            EligibilityResultActivity.class
        );

        intent.putExtra("RESULT", result);
        startActivity(intent);
    }

    private boolean validGrades() {

        EditText[] fields = {
            bm, english, maths, addMaths,
            physics, chemistry
        };

        for (EditText field : fields) {

            String grade = field.getText().toString()
                .trim().toUpperCase();

            if (grade.isEmpty()) {
                field.setError("Required");
                return false;
            }

            if (!isValidGrade(grade)) {
                field.setError("Enter a valid grade");
                return false;
            }
        }

        return true;
    }

    private boolean isValidGrade(String grade) {

        return grade.equals("A+") ||
               grade.equals("A") ||
               grade.equals("A-") ||
               grade.equals("B+") ||
               grade.equals("B") ||
               grade.equals("C+") ||
               grade.equals("C") ||
               grade.equals("D") ||
               grade.equals("E") ||
               grade.equals("G");
    }

    private int gradeValue(String grade) {

        switch (grade.trim().toUpperCase()) {
            case "A+": return 9;
            case "A": return 8;
            case "A-": return 7;
            case "B+": return 6;
            case "B": return 5;
            case "C+": return 4;
            case "C": return 3;
            case "D": return 2;
            case "E": return 1;
            default: return 0;
        }
    }

    private boolean atLeastC(EditText field) {
        return gradeValue(field.getText().toString()) >= 3;
    }

    private boolean isA(EditText field) {
        String g = field.getText().toString()
            .trim().toUpperCase();

        return g.equals("A") ||
               g.equals("A+") ||
               g.equals("A-");
    }

    private String checkGAPP() {

        boolean sponsored = applicantType.getSelectedItem()
            .toString().contains("Sponsored");

        if (sponsored) {

            int other;

            try {
                other = Integer.parseInt(
                    otherSubjects.getText().toString().trim()
                );
            } catch (Exception e) {
                return "Please enter the number of other subjects graded A.";
            }

            boolean eligible =
                isA(english) &&
                isA(addMaths) &&
                isA(physics) &&
                isA(chemistry) &&
                other >= 4;

            return eligible
                ? "Eligible for GAPP (Sponsored MARA criteria)."
                : "Not eligible based on the GAPP sponsored criteria entered.";
        }

        boolean eligible =
            atLeastC(english) &&
            atLeastC(maths) &&
            atLeastC(addMaths) &&
            atLeastC(physics) &&
            atLeastC(chemistry);

        return eligible
            ? "Eligible for GAPP (Private Candidate criteria)."
            : "Not eligible based on the GAPP private candidate criteria entered.";
    }

    private String checkGUFP() {

        String type = qualification.getSelectedItem().toString();

        if (type.equals("SPM")) {

            boolean eligible =
                atLeastC(bm) &&
                atLeastC(english) &&
                atLeastC(maths) &&
                atLeastC(addMaths) &&
                atLeastC(physics) &&
                atLeastC(chemistry);

            return eligible
                ? "Eligible for GUFP based on the published SPM criteria."
                : "Not eligible based on the GUFP SPM criteria entered.";
        }

        boolean eligible =
            atLeastC(maths) &&
            atLeastC(physics) &&
            atLeastC(chemistry) &&
            atLeastC(addMaths);

        int other;

        try {
            other = Integer.parseInt(
                otherSubjects.getText().toString().trim()
            );
        } catch (Exception e) {
            return "Please enter the number of additional O-Level/IGCSE subjects with minimum C.";
        }

        eligible = eligible && other >= 1;

        return eligible
            ? "Eligible for GUFP based on the published O-Level/IGCSE criteria."
            : "Not eligible based on the GUFP O-Level/IGCSE criteria entered.";
    }

    private void openOfficialRequirements() {
        Intent browser = new Intent(
            Intent.ACTION_VIEW,
            android.net.Uri.parse(
                "https://www.gmi.edu.my/diploma-programme-admission/"
            )
        );
        startActivity(browser);
    }
}
