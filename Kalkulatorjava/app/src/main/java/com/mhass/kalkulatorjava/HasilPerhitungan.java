package com.mhass.kalkulatorjava;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HasilPerhitungan extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil_perhitungan);

        Intent intent= getIntent();
        TextView tampillHitung = findViewById(R.id.tampilHitung);

        if (intent.hasExtra("pesanError")){
            tampillHitung.setText(intent.getStringExtra("pesanError"));

        }else{
            tampillHitung.setText(String.valueOf(intent.getDoubleExtra("hasil",0)));
        }
    }
}