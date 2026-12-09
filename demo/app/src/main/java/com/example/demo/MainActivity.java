package com.example.demo;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    // biến lưu cửa sổ EditText để xử lý
        EditText name;
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
    // thiết lập giao diện
            setContentView(R.layout.activity_main);
    // lấy cửa sổ EditText
            name = (EditText) findViewById(R.id.editText);
    // xử lý sự kiện bấm nút "Thoát"
            findViewById(R.id.button2).setOnClickListener(
                    new View.OnClickListener() {
                        @Override
    5
                        Viết mã xử lý
                        public void onClick(View v) { finish(); }
                    });
    // xử lý sự kiện bấm nút "HELLO"
            findViewById(R.id.button3).setOnClickListener(
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            String ten = name.getText().toString();
                            Toast.makeText(MainActivity.this, "CHÀO BẠN "
                                    + ten, Toast.LENGTH_LONG).show();
                        }
                    });
        }
}