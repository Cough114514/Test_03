package com.example.test_03;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListViewActivity extends AppCompatActivity {

    private static final String CHANNEL_ID = "animal_notification_channel";
    private static final int NOTIFICATION_ID = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_view);

        ListView listView = findViewById(R.id.listView_animals);

        // 准备数据
        int[] images = {R.drawable.cat, R.drawable.dog, R.drawable.elephant,
                R.drawable.lion, R.drawable.monkey, R.drawable.tiger};
        String[] names = {"小猫", "小狗", "大象", "狮子", "猴子", "老虎"};
        String[] descs = {"可爱的猫科动物", "人类最好的朋友", "陆地上最大的动物",
                "草原之王", "聪明灵巧的灵长类", "凶猛的森林之王"};

        List<Map<String, Object>> data = new ArrayList<>();
        for (int i = 0; i < names.length; i++) {
            Map<String, Object> item = new HashMap<>();
            item.put("image", images[i]);
            item.put("name", names[i]);
            item.put("desc", descs[i]);
            data.add(item);
        }

        SimpleAdapter adapter = new SimpleAdapter(this, data,
                R.layout.item_animal,
                new String[]{"image", "name", "desc"},
                new int[]{R.id.iv_animal, R.id.tv_animal_name, R.id.tv_animal_desc});

        // 设置图片绑定器
        adapter.setViewBinder((view, data1, textRepresentation) -> {
            if (view instanceof android.widget.ImageView && data1 instanceof Integer) {
                ((android.widget.ImageView) view).setImageResource((Integer) data1);
                return true;
            }
            return false;
        });

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Map<String, Object> item = (Map<String, Object>) parent.getItemAtPosition(position);
            String name = (String) item.get("name");
            String desc = (String) item.get("desc");

            // Toast提示
            Toast.makeText(this, "选中了: " + name, Toast.LENGTH_SHORT).show();

            // 发送通知
            sendNotification(name, desc);
        });
    }

    private void sendNotification(String title, String content) {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        // Android 8.0+ 需要创建通知渠道
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "动物通知",
                    NotificationManager.IMPORTANCE_DEFAULT);
            channel.setDescription("点击列表项发送的通知");
            notificationManager.createNotificationChannel(channel);
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(title)
                .setContentText(content)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        notificationManager.notify(NOTIFICATION_ID, builder.build());
    }
}
