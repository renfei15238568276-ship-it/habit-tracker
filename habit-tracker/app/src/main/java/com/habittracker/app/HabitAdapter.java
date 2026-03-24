package com.habittracker.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.HabitViewHolder> {
    private List<Habit> habits;
    private OnHabitClickListener listener;

    public interface OnHabitClickListener {
        void onHabitClick(Habit habit);
        void onCheckChanged(Habit habit, boolean isChecked);
    }

    public HabitAdapter(List<Habit> habits, OnHabitClickListener listener) {
        this.habits = habits;
        this.listener = listener;
    }

    @Override
    public HabitViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_habit, parent, false);
        return new HabitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(HabitViewHolder holder, int position) {
        Habit habit = habits.get(position);
        holder.habitIcon.setText(habit.getIcon());
        holder.habitName.setText(habit.getName());
        holder.habitStreak.setText("连续 " + habit.getStreakDays() + " 天");
        holder.habitCheck.setChecked(habit.isCompletedToday());
        
        holder.itemLayout.setOnClickListener(v -> {
            if (listener != null) listener.onHabitClick(habit);
        });
        
        holder.habitCheck.setOnCheckedChangeListener((btn, checked) -> {
            if (listener != null) listener.onCheckChanged(habit, checked);
        });
    }

    @Override
    public int getItemCount() { return habits.size(); }

    static class HabitViewHolder extends RecyclerView.ViewHolder {
        TextView habitIcon, habitName, habitStreak;
        CheckBox habitCheck;
        LinearLayout itemLayout;

        HabitViewHolder(View itemView) {
            super(itemView);
            habitIcon = itemView.findViewById(R.id.habitIcon);
            habitName = itemView.findViewById(R.id.habitName);
            habitStreak = itemView.findViewById(R.id.habitStreak);
            habitCheck = itemView.findViewById(R.id.habitCheck);
            itemLayout = itemView.findViewById(R.id.itemLayout);
        }
    }
}