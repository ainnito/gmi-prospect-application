package com.example.gmiprospect;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class EligibilityResultActivity extends AppCompatActivity {

    TextView txtResult;
    Button btnApply, btnBack;

    private static final String APPLY_URL =
        "https://gmi.vialing.com/oa/login";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility_result);

        txtResult = findViewById(R.id.txtResult);
        btnApply = findViewById(R.id.btnApply);
        btnBack = findViewById(R.id.btnBack);

        String result = getIntent().getStringExtra("RESULT");

        txtResult.setText(result);

        boolean eligible = result != null &&
            result.startsWith("Eligible");

        btnApply.setEnabled(eligible);

        if (eligible) {
            btnApply.setOnClickListener(v -> {
                Intent browser = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(APPLY_URL)
                );
                startActivity(browser);
            });
        }

        btnBack.setOnClickListener(v -> finish());
    }
}
