package com.example.gmiprospect;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CoursesActivity extends AppCompatActivity {

    TextView txtDiploma, txtGAPP, txtGUFP;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses);

        txtDiploma = findViewById(R.id.txtDiploma);
        txtGAPP = findViewById(R.id.txtGAPP);
        txtGUFP = findViewById(R.id.txtGUFP);

        txtDiploma.setText(
            "DIPLOMA PROGRAMMES\n\n" +
            "Electrical Engineering:\n" +
            "1. Diploma in Autotronics Engineering Technology\n" +
            "2. Diploma of Mechatronics Engineering Technology\n" +
            "3. Diploma in Engineering Technology (Sustainable Energy and Power Distribution)\n" +
            "4. Diploma of Electronics Engineering Technology (Computer)\n" +
            "5. Diploma of Engineering Technology (Instrumentation and Control)\n\n" +
            "Mechanical Engineering:\n" +
            "1. Diploma in Precision Tooling Engineering Technology\n" +
            "2. Diploma in Engineering Technology (Industrial Design)\n" +
            "3. Diploma in Industrial Quality Engineering Technology\n" +
            "4. Diploma in Innovative Product Design Engineering Technology\n" +
            "5. Diploma of Mechanical Engineering Technology (CNC Precision)\n" +
            "6. Diploma in Engineering Technology (Machine Tools Maintenance)\n" +
            "7. Diploma of Mechanical Engineering Technology (Manufacturing)\n\n" +
            "Computer and Information:\n" +
            "1. Diploma in Software Engineering\n" +
            "2. Diploma in Creative Multimedia\n" +
            "3. Diploma in Cyber Security Technology\n\n" +
            "Duration: 3 Years (6 Semesters)\n" +
            "Study Mode: Full Time"
        );

        txtGAPP.setText(
            "GERMAN UNIVERSITY PREPARATORY PROGRAMME (GAPP)\n\n" +
            "A preparatory programme for students planning to continue " +
            "engineering studies at Universities of Applied Sciences in Germany.\n\n" +
            "Programme duration: 20 months at GMI, followed by " +
            "6 months of intensive German language training in Germany.\n\n" +
            "Private Candidate Requirements:\n" +
            "SPM / IGCSE / O-Level or equivalent with minimum C in:\n" +
            "- English\n- Mathematics\n- Additional Mathematics\n" +
            "- Physics\n- Chemistry\n\n" +
            "Sponsored MARA Candidate:\n" +
            "SPM with A in English, Additional Mathematics, Physics, " +
            "Chemistry and 4 other subjects."
        );

        txtGUFP.setText(
            "GMI-UTP FOUNDATION PROGRAMME (GUFP)\n\n" +
            "A one-year Foundation Programme in Engineering and Science " +
            "in collaboration with Universiti Teknologi PETRONAS (UTP).\n\n" +
            "SPM Requirements:\n" +
            "Minimum C in:\n" +
            "- Bahasa Melayu\n- Mathematics\n- English\n" +
            "- Additional Mathematics\n- Physics\n- Chemistry\n\n" +
            "O-Level / IGCSE:\n" +
            "Minimum C or 60% in 5 subjects including Mathematics, " +
            "Physics, Chemistry, Additional Mathematics and one other subject."
        );

        findViewById(R.id.btnCourseBack).setOnClickListener(v -> finish());
    }
}
