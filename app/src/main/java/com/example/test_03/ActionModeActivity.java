package com.example.test_03;

import android.os.Bundle;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ActionModeActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayAdapter<String> adapter;
    private List<String> dataList;
    private ActionMode actionMode;
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_action_mode);

        listView = findViewById(R.id.listView_action);

        dataList = new ArrayList<>();
        dataList.add("项目一");
        dataList.add("项目二");
        dataList.add("项目三");
        dataList.add("项目四");
        dataList.add("项目五");
        dataList.add("项目六");

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_activated_1, dataList);
        listView.setAdapter(adapter);
        listView.setChoiceMode(AbsListView.CHOICE_MODE_SINGLE);

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            if (actionMode != null) {
                return false;
            }
            selectedPosition = position;
            actionMode = startActionMode(callback);
            view.setSelected(true);
            return true;
        });
    }

    private final ActionMode.Callback callback = new ActionMode.Callback() {
        @Override
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            mode.setTitle("请选择操作");
            mode.getMenuInflater().inflate(R.menu.menu_action_mode, menu);
            return true;
        }

        @Override
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            return false;
        }

        @Override
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            String selectedItem = dataList.get(selectedPosition);
            int id = item.getItemId();

            if (id == R.id.actionmode_edit) {
                Toast.makeText(ActionModeActivity.this,
                        "编辑: " + selectedItem, Toast.LENGTH_SHORT).show();
            } else if (id == R.id.actionmode_delete) {
                dataList.remove(selectedPosition);
                adapter.notifyDataSetChanged();
                Toast.makeText(ActionModeActivity.this,
                        "删除了: " + selectedItem, Toast.LENGTH_SHORT).show();
            } else if (id == R.id.actionmode_share) {
                Toast.makeText(ActionModeActivity.this,
                        "分享: " + selectedItem, Toast.LENGTH_SHORT).show();
            } else if (id == R.id.actionmode_select_all) {
                Toast.makeText(ActionModeActivity.this,
                        "全选了所有项目", Toast.LENGTH_SHORT).show();
            }

            mode.finish();
            return true;
        }

        @Override
        public void onDestroyActionMode(ActionMode mode) {
            actionMode = null;
            listView.clearChoices();
            adapter.notifyDataSetChanged();
        }
    };
}
