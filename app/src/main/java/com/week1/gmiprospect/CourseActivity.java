package com.week1.gmiprospect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CourseActivity extends AppCompatActivity {

    private Spinner spCategory, spDepartment, spCourse;
    private TextView txtDepartmentHeader, txtCourseHeader;
    private TextView txtCourseName, txtDetails;
    private Button btnApply, btnBack;

    private final String[] categories = {
            "Select Category",
            "Diploma Programmes",
            "GAPP Programme",
            "GUFP Programme"
    };

    private final String[] diplomaDepartments = {
            "Select Diploma Field",
            "Electrical Engineering",
            "Mechanical Engineering",
            "Computer and Information"
    };

    // Electrical Engineering courses
    private final String[] electricalCourses = {
            "Select Course",
            "Mechatronics Engineering Technology",
            "Engineering Technology (Sustainable Energy and Power Distribution)",
            "Electronics Engineering Technology (Computer)"
    };

    private final String[] electricalCodes = {
            "",
            "R2/0521/4/0002",
            "R2/522/4/0017",
            "R3/0741/4/0013"
    };

    private final String[] electricalDescriptions = {
            "",
            "Focuses on mechatronics, robotics, industrial automation, sensors, and automated control systems.",
            "Focuses on sustainable energy systems, smart grid, and electrical power distribution technology.",
            "Focuses on electronics, computer hardware, microcontrollers, and electronic control systems."
    };

    // Mechanical Engineering courses
    private final String[] mechanicalCourses = {
            "Select Course",
            "Precision Tooling Engineering Technology",
            "Engineering Technology (Industrial Design)",
            "Industrial Quality Engineering Technology"
    };

    private final String[] mechanicalCodes = {
            "",
            "R2/0714/4/0013",
            "R2/0741/4/0010",
            "R/0741/4/0001"
    };

    private final String[] mechanicalDescriptions = {
            "",
            "Focuses on precision manufacturing, mold and die design, tooling engineering, and CNC machining technology.",
            "Focuses on industrial product design, technical drawing, 3D computer-aided design (CAD), and product development.",
            "Focuses on industrial quality control, quality management systems, precision measurement, and inspection technology."
    };

    // Computer and Information courses
    private final String[] computerCourses = {
            "Select Course",
            "Cyber Security Technology",
            "Creative Multimedia",
            "Software Engineering"
    };

    private final String[] computerCodes = {
            "",
            "R3/0613/4/0043",
            "R2/0211/4/0171",
            "R/0612/4/0007"
    };

    private final String[] computerDescriptions = {
            "",
            "Focuses on computer network security, ethical hacking, digital forensics, and protection of digital systems.",
            "Focuses on digital media production, graphic design, 2D/3D animation, and interactive multimedia design.",
            "Focuses on programming languages, software development, mobile/web app design, and database systems."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses);

        spCategory = findViewById(R.id.spCategory);
        spDepartment = findViewById(R.id.spDepartment);
        spCourse = findViewById(R.id.spCourse);

        txtDepartmentHeader = findViewById(R.id.txtDepartmentHeader);
        txtCourseHeader = findViewById(R.id.txtCourseHeader);

        txtCourseName = findViewById(R.id.txtCourseName);
        txtDetails = findViewById(R.id.txtDetails);
        btnApply = findViewById(R.id.btnApplyCourse);
        btnBack = findViewById(R.id.btnBack);

        setupSpinner(spCategory, categories);
        setupSpinner(spDepartment, diplomaDepartments);

        hideAllSubSpinners();

        // Main Category selection
        spCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                clearDetails();

                if (position == 1) { // Diploma Programmes
                    txtDepartmentHeader.setVisibility(View.VISIBLE);
                    spDepartment.setVisibility(View.VISIBLE);
                    spDepartment.setSelection(0);

                    txtCourseHeader.setVisibility(View.GONE);
                    spCourse.setVisibility(View.GONE);

                } else if (position == 2) { // GAPP
                    hideAllSubSpinners();
                    showGAPPDetails();

                } else if (position == 3) { // GUFP
                    hideAllSubSpinners();
                    showGUFPDetails();

                } else {
                    hideAllSubSpinners();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Department selection
        spDepartment.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                clearDetails();

                if (spCategory.getSelectedItemPosition() != 1) {
                    return;
                }

                if (position == 1) { // Electrical Engineering
                    txtCourseHeader.setVisibility(View.VISIBLE);
                    spCourse.setVisibility(View.VISIBLE);
                    setupSpinner(spCourse, electricalCourses);

                } else if (position == 2) { // Mechanical Engineering
                    txtCourseHeader.setVisibility(View.VISIBLE);
                    spCourse.setVisibility(View.VISIBLE);
                    setupSpinner(spCourse, mechanicalCourses);

                } else if (position == 3) { // Computer and Information
                    txtCourseHeader.setVisibility(View.VISIBLE);
                    spCourse.setVisibility(View.VISIBLE);
                    setupSpinner(spCourse, computerCourses);

                } else {
                    txtCourseHeader.setVisibility(View.GONE);
                    spCourse.setVisibility(View.GONE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Course selection
        spCourse.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0 || spCategory.getSelectedItemPosition() != 1) {
                    clearDetails();
                    return;
                }

                int deptPos = spDepartment.getSelectedItemPosition();
                if (deptPos == 1) { // Electrical
                    showCourseInfo(
                            electricalCourses[position],
                            electricalCodes[position],
                            electricalDescriptions[position]
                    );
                } else if (deptPos == 2) { // Mechanical
                    showCourseInfo(
                            mechanicalCourses[position],
                            mechanicalCodes[position],
                            mechanicalDescriptions[position]
                    );
                } else if (deptPos == 3) { // Computer & Info
                    showCourseInfo(
                            computerCourses[position],
                            computerCodes[position],
                            computerDescriptions[position]
                    );
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Apply Online button
        btnApply.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://gmi.vialing.com/oa/login")
            );
            startActivity(intent);
        });

        // Back button
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
    }

    private void hideAllSubSpinners() {
        txtDepartmentHeader.setVisibility(View.GONE);
        spDepartment.setVisibility(View.GONE);
        txtCourseHeader.setVisibility(View.GONE);
        spCourse.setVisibility(View.GONE);
    }

    private void clearDetails() {
        txtCourseName.setText("");
        txtDetails.setText("");
        btnApply.setVisibility(View.GONE);
    }

    private void showCourseInfo(String courseName, String code, String description) {
        txtCourseName.setText(courseName);

        String details =
                "PROGRAMME INFORMATION\n\n" +
                        "Programme Code:\n" + code +
                        "\n\nProgramme Description:\n" + description +
                        "\n\nProgramme Duration:\n6 Semesters / 3 Years" +
                        "\n\nProgramme Fee:\nRM 33,324" +
                        "\n\nStudy Mode:\nFull Time" +
                        "\n\nAccreditation Status:\nAccredited";

        txtDetails.setText(details);
        btnApply.setText("APPLY ONLINE");
        btnApply.setVisibility(View.VISIBLE);
    }

    private void showGAPPDetails() {
        txtCourseName.setText("German A Levels Preparatory Programme (GAPP)");

        String details =
                "PROGRAMME INFORMATION\n\n" +
                        "Programme Name:\nGerman A Levels Preparatory Programme (GAPP)" +
                        "\n\nProgramme Code:\nR3/0011/3/0134" +
                        "\n\nProgramme Category:\nPre-University Programme" +
                        "\n\nPROGRAMME DESCRIPTION\n\nThe German A Levels Preparatory Programme (GAPP) prepares students for engineering degree studies at Universities of Applied Sciences in Germany." +
                        "\n\nPROGRAMME DURATION\n\n20 months preparatory programme at GMI.\n6 months intensive German language training in Germany." +
                        "\n\nPROGRAMME FEES\n\nTuition Fee: RM 40,000 for 4 semesters." +
                        "\n\nSTUDY MODE:\nFull Time" +
                        "\n\nSUBJECTS OFFERED:\n1. Mathematics\n2. Physics\n3. Chemistry\n4. German Language" +
                        "\n\nOFFICIAL WEBSITE:\nhttps://www.gmi.edu.my/pre-university-programme/german-a-level-preparatory-programme-gapp/";

        txtDetails.setText(details);
        btnApply.setText("APPLY ONLINE");
        btnApply.setVisibility(View.VISIBLE);
    }

    private void showGUFPDetails() {
        txtCourseName.setText("GMI-UTP Foundation Programme (GUFP)");

        String details =
                "PROGRAMME INFORMATION\n\n" +
                        "Programme Name:\nGMI-UTP Foundation Programme (GUFP)" +
                        "\n\nProgramme Code:\nR/0011/3/0218" +
                        "\n\nProgramme Category:\nFoundation / Pre-University" +
                        "\n\nPROGRAMME DESCRIPTION\n\nThe GMI-UTP Foundation Programme (GUFP) is a collaboration between GMI and UTP to prepare students for undergraduate engineering and science studies." +
                        "\n\nPROGRAMME DURATION\n\n1 Year / 3 Trimesters" +
                        "\n\nSTUDY MODE:\nFull Time" +
                        "\n\nOFFICIAL WEBSITE:\nhttps://www.gmi.edu.my/gmi-utp-foundation-studies-programme/";

        txtDetails.setText(details);
        btnApply.setText("APPLY ONLINE");
        btnApply.setVisibility(View.VISIBLE);
    }

    private void setupSpinner(Spinner spinner, String[] items) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                items
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }
}
