package com.frantiko.wargart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        EditText username = findViewById(R.id.username);
        EditText password = findViewById(R.id.password);
        Spinner status = findViewById(R.id.status);

        findViewById(R.id.auth_link).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
        findViewById(R.id.auth_button).setOnClickListener(v -> {
            if (!FormInput.validate(username, password)) {
                return;
            }
            Intent intent = new Intent(this, DashboardActivity.class);
            intent.putExtra(DashboardActivity.EXTRA_USERNAME, FormInput.value(username));
            intent.putExtra(DashboardActivity.EXTRA_STATUS, status.getSelectedItem().toString());
            startActivity(intent);
            finish();
        });
    }
}
