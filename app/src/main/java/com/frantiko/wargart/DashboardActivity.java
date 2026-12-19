package com.frantiko.wargart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {
    static final String EXTRA_USERNAME = "username";
    static final String EXTRA_STATUS = "status";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView username = findViewById(R.id.dashboard_username);
        TextView status = findViewById(R.id.dashboard_status);
        username.setText(getString(R.string.greeting, getIntent().getStringExtra(EXTRA_USERNAME)));
        status.setText(isAdmin() ? R.string.admin : R.string.user);

        findViewById(R.id.logout).setOnClickListener(v -> {
            Intent login = new Intent(this, LoginActivity.class);
            login.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(login);
            finish();
        });

        BottomNavigationView navigation = findViewById(R.id.bottom_navigation);
        if (!isAdmin()) {
            navigation.getMenu().findItem(R.id.nav_warga).setVisible(false);
        }
        navigation.setOnItemSelectedListener(item -> openSection(item.getItemId()));
        navigation.setOnItemReselectedListener(item -> { });

        // FragmentManager restores the active fragment after a configuration change.
        if (savedInstanceState == null) {
            openSection(R.id.nav_pengumuman);
        }
    }

    boolean isAdmin() {
        return getString(R.string.admin).equals(getIntent().getStringExtra(EXTRA_STATUS));
    }

    private boolean openSection(int id) {
        Fragment fragment;
        if (id == R.id.nav_pengumuman) {
            fragment = new PengumumanFragment();
        } else if (id == R.id.nav_pengaduan) {
            fragment = new PengaduanFragment();
        } else if (id == R.id.nav_warga && isAdmin()) {
            fragment = new DataWargaFragment();
        } else {
            return false;
        }
        getSupportFragmentManager().beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragment_container, fragment)
                .commit();
        return true;
    }
}
