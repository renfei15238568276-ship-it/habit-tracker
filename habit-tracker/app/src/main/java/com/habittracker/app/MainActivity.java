package com.habittracker.app;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MainActivity extends AppCompatActivity implements HabitAdapter.OnHabitClickListener {
    private List<Habit> habits = new ArrayList<>();
    private HabitAdapter adapter;
    private StorageUtil storage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        storage = new StorageUtil(this);
        habits = storage.loadHabits();
        if (habits.isEmpty()) {
            habits.add(new Habit(UUID.randomUUID().toString(), "喝水", "💧"));
            habits.add(new Habit(UUID.randomUUID().toString(), "运动", "🏃"));
            habits.add(new Habit(UUID.randomUUID().toString(), "读书", "📖"));
        }
        
        adapter = new HabitAdapter(habits, this);
        RecyclerView recyclerView = findViewById(R.id.habitList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        
        FloatingActionButton addBtn = findViewById(R.id.addBtn);
        addBtn.setOnClickListener(v -> showAddHabitDialog());
    }

    private void showAddHabitDialog() {
        EditText input = new EditText(this);
        input.setHint("输入习惯名称");
        new AlertDialog.Builder(this)
            .setTitle("新增习惯")
            .setView(input)
            .setPositiveButton("添加", (dialog, which) -> {
                String name = input.getText().toString().trim();
                if (!name.isEmpty()) {
                    habits.add(new Habit(UUID.randomUUID().toString(), name, "✓"));
                    adapter.notifyItemInserted(habits.size() - 1);
                    saveData();
                }
            })
            .setNegativeButton("取消", null)
            .show();
    }

    @Override
    public void onHabitClick(Habit habit) {
        new AlertDialog.Builder(this)
            .setTitle("删除习惯")
            .setMessage("确定删除 \"" + habit.getName() + "\" 吗？")
            .setPositiveButton("删除", (dialog, which) -> {
                int pos = habits.indexOf(habit);
                habits.remove(habit);
                adapter.notifyItemRemoved(pos);
                saveData();
            })
            .setNegativeButton("取消", null)
            .show();
    }

    @Override
    public void onCheckChanged(Habit habit, boolean isChecked) {
        habit.toggleToday();
        adapter.notifyItemChanged(habits.indexOf(habit));
        saveData();
        Toast.makeText(this, isChecked ? "已完成 ✓" : "已取消", Toast.LENGTH_SHORT).show();
    }

    private void saveData() {
        storage.saveHabits(habits);
    }
}