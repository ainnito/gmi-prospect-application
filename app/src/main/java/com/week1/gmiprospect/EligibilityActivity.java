
package com.week1.gmiprospect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class EligibilityActivity extends AppCompatActivity {

    Spinner spProgram, spQualification;
    Spinner spMath, spAdditionalMath;
    Spinner spPhysics, spChemistry, spEnglish;

    EditText etCGPA;
    Button btnAddSubject, btnCheck, btnApply, btnBack;
    TextView tvResult;
    LinearLayout otherSubjectsContainer;

    ArrayList<EditText> subjectNames = new ArrayList<>();
    ArrayList<Spinner> subjectGrades = new ArrayList<>();

    String[] courses = {
            "Engineering Technology (Industrial Design)",
            "Industrial Quality Engineering Technology",
            "Engineering Technology (Sustainable Energy and Power Distribution)",
            "Electronics Engineering Technology (Computer)",
            "Cyber Security Technology",
            "Creative Multimedia",
            "Software Engineering",
            "Precision Tooling Engineering Technology",
            "German A Levels Preparatory Programme (GAPP)",
            "GMI-UTP Foundation Programme (GUFP)"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility);

        spProgram = findViewById(R.id.spProgram);
        spQualification = findViewById(R.id.spQualification);

        spMath = findViewById(R.id.spMath);
        spAdditionalMath = findViewById(R.id.spAdditionalMath);
        spPhysics = findViewById(R.id.spPhysics);
        spChemistry = findViewById(R.id.spChemistry);
        spEnglish = findViewById(R.id.spEnglish);

        etCGPA = findViewById(R.id.etCGPA);

        otherSubjectsContainer =
                findViewById(R.id.otherSubjectsContainer);

        btnAddSubject = findViewById(R.id.btnAddSubject);
        btnCheck = findViewById(R.id.btnCheck);
        btnApply = findViewById(R.id.btnApply);
        btnBack = findViewById(R.id.btnBack);
        tvResult = findViewById(R.id.tvResult);

        // Students no longer choose a programme.
        if (spProgram != null) {
            spProgram.setVisibility(View.GONE);
        }

        btnApply.setVisibility(View.GONE);

        btnAddSubject.setOnClickListener(v -> addSubject());

        btnCheck.setOnClickListener(v -> checkEligibility());

        btnApply.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://gmi.vialing.com/oa/login")
            );
            startActivity(intent);
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void addSubject() {

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.VERTICAL);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
        params.bottomMargin = 20;
        row.setLayoutParams(params);

        EditText etSubject = new EditText(this);
        etSubject.setHint("Enter subject name");
        etSubject.setSingleLine(true);
        row.addView(etSubject);

        Spinner spGrade = new Spinner(this);

        String[] grades = {
                "Select Grade",
                "A+", "A", "A-",
                "B+", "B", "C+", "C",
                "D", "E", "G"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        grades
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spGrade.setAdapter(adapter);
        row.addView(spGrade);

        Button btnRemove = new Button(this);
        btnRemove.setText("Remove Subject");

        btnRemove.setOnClickListener(v -> {
            otherSubjectsContainer.removeView(row);
            subjectNames.remove(etSubject);
            subjectGrades.remove(spGrade);
        });

        row.addView(btnRemove);
        otherSubjectsContainer.addView(row);

        subjectNames.add(etSubject);
        subjectGrades.add(spGrade);
    }

    private boolean isCredit(String grade) {
        return grade.equals("A+")
                || grade.equals("A")
                || grade.equals("A-")
                || grade.equals("B+")
                || grade.equals("B")
                || grade.equals("C+")
                || grade.equals("C");
    }

    private boolean isPass(String grade) {
        return isCredit(grade)
                || grade.equals("D")
                || grade.equals("E");
    }

    private String getGrade(Spinner spinner) {
        return spinner.getSelectedItem().toString();
    }

    private void checkEligibility() {

        btnApply.setVisibility(View.GONE);
        tvResult.setText("");

        String qualification =
                spQualification.getSelectedItem().toString();

        // Certificate / Diploma qualification
        if (!qualification.equals("SPM")) {

            String cgpaText =
                    etCGPA.getText().toString().trim();

            if (cgpaText.isEmpty()) {
                etCGPA.setError("Please enter your CGPA");
                return;
            }

            double cgpa;

            try {
                cgpa = Double.parseDouble(cgpaText);
            } catch (NumberFormatException e) {
                etCGPA.setError("Invalid CGPA");
                return;
            }

            if (cgpa < 0 || cgpa > 4.0) {
                etCGPA.setError("Enter CGPA between 0.00 and 4.00");
                return;
            }

            StringBuilder result = new StringBuilder();

            result.append("QUALIFICATION REVIEW\n\n");
            result.append("Your CGPA: ")
                    .append(String.format(
                            java.util.Locale.US,
                            "%.2f", cgpa
                    ));

            result.append("\n\nPROGRAMMES TO VERIFY:\n\n");

            for (String course : courses) {
                result.append("• ").append(course).append("\n");
            }

            result.append(
                    "\nAdmission requirements for Diploma/Certificate " +
                            "holders need confirmation from GMI. " +
                            "A CGPA alone cannot determine eligibility " +
                            "for all ten programmes."
            );

            tvResult.setText(result.toString());
            return;
        }

        // Read SPM grades
        String math = getGrade(spMath);
        String addMath = getGrade(spAdditionalMath);
        String physics = getGrade(spPhysics);
        String chemistry = getGrade(spChemistry);
        String english = getGrade(spEnglish);

        String[] fixedGrades = {
                math, addMath, physics, chemistry, english
        };

        for (String grade : fixedGrades) {
            if (grade.equals("Select Grade")) {
                Toast.makeText(
                        this,
                        "Please select all five subject grades",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
        }

        int totalCredits = 0;
        int otherCredits = 0;

        for (String grade : fixedGrades) {
            if (isCredit(grade)) {
                totalCredits++;
            }
        }

        // Check additional subjects
        for (int i = 0; i < subjectNames.size(); i++) {

            String subject =
                    subjectNames.get(i).getText()
                            .toString().trim();

            String grade =
                    getGrade(subjectGrades.get(i));

            if (subject.isEmpty()
                    || grade.equals("Select Grade")) {

                Toast.makeText(
                        this,
                        "Complete all additional subjects",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (isCredit(grade)) {
                otherCredits++;
                totalCredits++;
            }
        }

        // Existing preliminary screening rules
        boolean engineering =
                isCredit(math)
                        && (isCredit(physics) || isCredit(chemistry))
                        && totalCredits >= 3
                        && isPass(english);

        boolean computing =
                isCredit(math)
                        && totalCredits >= 3;

        boolean multimedia =
                totalCredits >= 3;

        boolean gapp =
                isCredit(english)
                        && isCredit(math)
                        && isCredit(addMath)
                        && isCredit(physics)
                        && isCredit(chemistry);

        boolean gufp =
                isCredit(math)
                        && isCredit(addMath)
                        && isCredit(physics)
                        && isCredit(chemistry)
                        && otherCredits >= 1;

        // Match all ten programmes
        boolean[] eligible = {
                engineering,  // Industrial Design
                engineering,  // Industrial Quality
                engineering,  // Sustainable Energy
                engineering,  // Electronics Computer
                computing,    // Cyber Security
                multimedia,   // Creative Multimedia
                computing,    // Software Engineering
                engineering,  // Precision Tooling
                gapp,         // GAPP
                gufp          // GUFP
        };

        String[] requirements = {
                "Requires Mathematics credit, Physics or Chemistry credit, "
                        + "at least 3 credits and English pass.",
                "Requires Mathematics credit, Physics or Chemistry credit, "
                        + "at least 3 credits and English pass.",
                "Requires Mathematics credit, Physics or Chemistry credit, "
                        + "at least 3 credits and English pass.",
                "Requires Mathematics credit, Physics or Chemistry credit, "
                        + "at least 3 credits and English pass.",
                "Requires Mathematics credit and at least 3 credits.",
                "Requires at least 3 credits.",
                "Requires Mathematics credit and at least 3 credits.",
                "Requires Mathematics credit, Physics or Chemistry credit, "
                        + "at least 3 credits and English pass.",
                "Requires credits in English, Mathematics, "
                        + "Additional Mathematics, Physics and Chemistry.",
                "Requires credits in Mathematics, Additional Mathematics, "
                        + "Physics, Chemistry and at least one additional subject."
        };

        StringBuilder eligibleList = new StringBuilder();
        StringBuilder notEligibleList = new StringBuilder();

        int eligibleCount = 0;

        for (int i = 0; i < courses.length; i++) {

            if (eligible[i]) {
                eligibleCount++;

                eligibleList.append("✓ ")
                        .append(courses[i])
                        .append("\n\n");

            } else {
                notEligibleList.append("✗ ")
                        .append(courses[i])
                        .append("\n")
                        .append(requirements[i])
                        .append("\n\n");
            }
        }

        StringBuilder result = new StringBuilder();

        result.append("SPM ELIGIBILITY RESULT\n\n");

        result.append("Total Credits: ")
                .append(totalCredits)
                .append("\n");

        result.append("Matched Programmes: ")
                .append(eligibleCount)
                .append(" / ")
                .append(courses.length)
                .append("\n\n");

        result.append("ELIGIBLE COURSES\n\n");

        if (eligibleCount > 0) {
            result.append(eligibleList);
        } else {
            result.append("No programmes matched.\n\n");
        }

        result.append("NOT ELIGIBLE COURSES\n\n");

        if (eligibleCount == courses.length) {
            result.append("None\n\n");
        } else {
            result.append(notEligibleList);
        }

        result.append(
                "\nIMPORTANT: These results are based on " +
                        "preliminary project screening rules. " +
                        "Please confirm official entry requirements " +
                        "with GMI before applying."
        );

        tvResult.setText(result.toString());

        if (eligibleCount > 0) {
            btnApply.setVisibility(View.VISIBLE);
        }
    }
}
