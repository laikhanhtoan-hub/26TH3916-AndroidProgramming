package com.example.thuchanhchuyenmh;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnManHinh2=findViewById(R.id.btnmh2);

        btnManHinh2.setOnClickListener(BoLangNgheChuyenMH);
    }

    View.OnClickListener BoLangNgheChuyenMH=new View.OnClickListener() {
        @Override
        public void onClick(View v) {

            Intent thuKichHoatMH1=new Intent(MainActivity2.this,MainActivity.class);

            startActivity(thuKichHoatMH1);
        }
    };

}