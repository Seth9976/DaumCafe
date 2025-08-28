package net.daum.android.cafe.model.schedule;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class ScheduleResult extends RequestResult {
    private boolean admin;
    private int calendarId;
    private List scheduleList;
    private String startTime;

    public ScheduleResult() {
        super();
        this.scheduleList = new ArrayList();
    }

    public int getCalendarId() {
        return this.calendarId;
    }

    public List getScheduleList() {
        return this.scheduleList;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public boolean isAdmin() {
        return this.admin;
    }
}

