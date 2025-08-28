package net.daum.android.cafe.model.schedule;

import java.io.Serializable;

public class ScheduleCategory implements Serializable {
    private int categoryId;
    private String color;
    private boolean isChecked;
    private String name;

    public ScheduleCategory() {
        super();
        this.isChecked = false;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public String getColor() {
        return this.color;
    }

    public String getName() {
        return this.name;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setCategoryId(int v) {
        this.categoryId = v;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public void setColor(String s) {
        this.color = s;
    }

    public void setName(String s) {
        this.name = s;
    }
}

