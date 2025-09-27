package com.urielby.actividad06;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.urielby.actividad06.R;

public class Scene2Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(com.urielby.actividad06.R.layout.scene2_activity);
        ImageView gifView = findViewById(R.id.gifView1);
        Glide.with(this)
                .asGif()
                .load(R.drawable.optimusvsmegatron)
                .into(gifView);
        Button btnNext = findViewById(R.id.btnNext2);
        btnNext.setOnClickListener(view -> {
            Intent intent = new Intent(Scene2Activity.this, Scene1Activity.class);
            startActivity(intent);
            finish();
        });
    }
}