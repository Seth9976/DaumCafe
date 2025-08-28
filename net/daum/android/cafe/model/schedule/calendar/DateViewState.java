package net.daum.android.cafe.model.schedule.calendar;

import java.util.List;

public class DateViewState {
    private final int date;
    private List eventColors;
    private boolean selected;
    private final boolean today;

    public DateViewState(int v, boolean z, List list0) {
        super();
        this.date = v;
        this.today = z;
        this.eventColors = list0;
    }

    public int getDate() {
        return this.date;
    }

    public List getEventColors() {
        return this.eventColors;
    }

    public boolean isNoEvents() {
        return this.eventColors == null || this.eventColors.isEmpty();
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isToday() {
        return this.today;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }
}

