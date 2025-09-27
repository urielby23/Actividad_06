package com.urielby.actividad06;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class LoadingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.animacion);

        // Espera 3 segundos y navega a Scene2
        new Handler().postDelayed(() -> {
            Intent i = new Intent(LoadingActivity.this, Scene2Activity.class);
            startActivity(i);
            finish();
        }, 3000);
    }
}
