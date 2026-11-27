package com.example.test_03;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btn1 = findViewById(R.id.btn_experiment1);
        Button btn2 = findViewById(R.id.btn_experiment2);
        Button btn3 = findViewById(R.id.btn_experiment3);
        Button btn4 = findViewById(R.id.btn_experiment4);
        Button btn5 = findViewById(R.id.btn_experiment5);

        btn1.setOnClickListener(v -> startActivity(new Intent(this, ListViewActivity.class)));
        btn2.setOnClickListener(v -> startActivity(new Intent(this, DialogActivity.class)));
        btn3.setOnClickListener(v -> startActivity(new Intent(this, MenuActivity.class)));
        btn4.setOnClickListener(v -> startActivity(new Intent(this, ActionModeActivity.class)));
        btn5.setOnClickListener(v -> startActivity(new Intent(this, RecyclerViewActivity.class)));
    }
}
