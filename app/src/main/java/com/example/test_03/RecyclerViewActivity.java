package com.example.test_03;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RecyclerViewActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AnimalAdapter adapter;
    private List<Animal> animalList;

    private static final int[] IMAGES = {R.drawable.cat, R.drawable.dog, R.drawable.elephant,
            R.drawable.lion, R.drawable.monkey, R.drawable.tiger};
    private static final String[] NAMES = {"小猫", "小狗", "大象", "狮子", "猴子", "老虎"};
    private static final String[] DESCS = {"可爱的猫科动物", "人类最好的朋友", "陆地上最大的动物",
            "草原之王", "聪明灵巧的灵长类", "凶猛的森林之王"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        recyclerView = findViewById(R.id.recyclerView_animals);
        Button btnAdd = findViewById(R.id.btn_add);

        // 初始化数据
        animalList = new ArrayList<>();
        for (int i = 0; i < NAMES.length; i++) {
            animalList.add(new Animal(IMAGES[i], NAMES[i], DESCS[i]));
        }

        adapter = new AnimalAdapter(animalList, position -> {
            Animal animal = animalList.get(position);
            Toast.makeText(this, "点击了: " + animal.getName(), Toast.LENGTH_SHORT).show();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // 添加记录按钮
        btnAdd.setOnClickListener(v -> {
            Random random = new Random();
            int index = random.nextInt(NAMES.length);
            adapter.addItem(new Animal(IMAGES[index], NAMES[index] + "(新)", DESCS[index]));
            Toast.makeText(this, "已添加一条记录", Toast.LENGTH_SHORT).show();
        });
    }
}
