package com.habittracker.app;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class StorageUtil {
    private static final String PREFS_NAME = "habit_tracker";
    private static final String HABITS_KEY = "habits";
    private SharedPreferences prefs;

    public StorageUtil(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public List<Habit> loadHabits() {
        List<Habit> habits = new ArrayList<>();
        try {
            String data = prefs.getString(HABITS_KEY, "[]");
            JSONArray jsonArray = new JSONArray(data);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                Habit habit = new Habit(
                    obj.getString("id"),
                    obj.getString("name"),
                    obj.optString("icon", "✓")
                );
                JSONArray dates = obj.getJSONArray("completedDates");
                for (int j = 0; j < dates.length(); j++) {
                    habit.getCompletedDates().add(dates.getString(j));
                }
                habits.add(habit);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return habits;
    }

    public void saveHabits(List<Habit> habits) {
        try {
            JSONArray jsonArray = new JSONArray();
            for (Habit h : habits) {
                JSONObject obj = new JSONObject();
                obj.put("id", h.getId());
                obj.put("name", h.getName());
                obj.put("icon", h.getIcon());
                obj.put("completedDates", new JSONArray(h.getCompletedDates()));
                obj.put("createdAt", h.getCreatedAt());
                jsonArray.put(obj);
            }
            prefs.edit().putString(HABITS_KEY, jsonArray.toString()).apply();
        } catch (Exception e) { e.printStackTrace(); }
    }
}