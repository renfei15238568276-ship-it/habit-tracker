package com.habittracker.app;

import java.util.ArrayList;
import java.util.List;

public class Habit {
    private String id;
    private String name;
    private String icon;
    private List<String> completedDates;
    private long createdAt;

    public Habit(String id, String name, String icon) {
        this.id = id;
        this.name = name;
        this.icon = icon;
        this.completedDates = new ArrayList<>();
        this.createdAt = System.currentTimeMillis();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getIcon() { return icon; }
    public List<String> getCompletedDates() { return completedDates; }
    public long getCreatedAt() { return createdAt; }

    public void setName(String name) { this.name = name; }
    public void setIcon(String icon) { this.icon = icon; }

    public boolean isCompletedToday() {
        String today = getTodayDate();
        return completedDates.contains(today);
    }

    public void toggleToday() {
        String today = getTodayDate();
        if (completedDates.contains(today)) {
            completedDates.remove(today);
        } else {
            completedDates.add(today);
        }
    }

    public int getStreakDays() {
        if (completedDates.isEmpty()) return 0;
        
        java.util.Collections.sort(completedDates);
        int streak = 0;
        java.util.Calendar cal = java.util.Calendar.getInstance();
        
        for (int i = 0; i < 365; i++) {
            String dateStr = String.format("%tF", cal);
            if (completedDates.contains(dateStr)) {
                streak++;
                cal.add(java.util.Calendar.DAY_OF_YEAR, -1);
            } else {
                break;
            }
        }
        return streak;
    }

    public static String getTodayDate() {
        return String.format("%tF", java.util.Calendar.getInstance());
    }

    public String toJson() {
        return String.format("{\"id\":\"%s\",\"name\":\"%s\",\"icon\":\"%s\",\"completedDates\":%s,\"createdAt\":%d}",
            id, name, icon, completedDates.toString().replace("'", "\""), createdAt);
    }
}