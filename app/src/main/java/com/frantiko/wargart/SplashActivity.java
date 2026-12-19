package com.frantiko.wargart;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    private static final String STATE_DEADLINE = "deadline";
    private final Handler handler = new Handler(Looper.getMainLooper());
    private long deadline;
    private final Runnable openLogin = () -> {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        deadline = savedInstanceState == null
                ? SystemClock.elapsedRealtime() + 3000
                : savedInstanceState.getLong(STATE_DEADLINE);
    }

    @Override
    protected void onStart() {
        super.onStart();
        handler.postDelayed(openLogin, Math.max(0, deadline - SystemClock.elapsedRealtime()));
    }

    @Override
    protected void onStop() {
        handler.removeCallbacks(openLogin);
        super.onStop();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putLong(STATE_DEADLINE, deadline);
        super.onSaveInstanceState(outState);
    }
}
