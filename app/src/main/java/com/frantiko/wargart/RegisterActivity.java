package com.frantiko.wargart;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        TextView title = findViewById(R.id.auth_title);
        TextView button = findViewById(R.id.auth_button);
        TextView link = findViewById(R.id.auth_link);
        title.setText(R.string.register_title);
        button.setText(R.string.register);
        link.setText(R.string.to_login);
        link.setOnClickListener(v -> finish());
    }
}
