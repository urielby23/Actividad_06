package com.urielby.actividad06;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // si no necesitas mostrar layout de MainActivity, no hagas setContentView
        // setContentView(R.layout.activity_main);

        // Abrir Scene1Activity y cerrar MainActivity para que la pila quede limpia
        Intent i = new Intent(MainActivity.this, Scene1Activity.class);
        startActivity(i);
        finish();
    }
}