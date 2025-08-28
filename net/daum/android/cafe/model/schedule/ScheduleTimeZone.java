package net.daum.android.cafe.model.schedule;

import java.io.Serializable;

public class ScheduleTimeZone implements Serializable {
    private String name;
    private String timezone;
    private int timezoneId;

    public ScheduleTimeZone() {
        super();
    }

    public static ScheduleTimeZone getDefaultTimezone() {
        ScheduleTimeZone scheduleTimeZone0 = new ScheduleTimeZone();
        scheduleTimeZone0.setName("서울");
        scheduleTimeZone0.setTimezone("Asia/Seoul");
        scheduleTimeZone0.setTimezoneId(1);
        return scheduleTimeZone0;
    }

    public String getName() {
        return this.name;
    }

    public String getTimezone() {
        return this.timezone;
    }

    public int getTimezoneId() {
        return this.timezoneId;
    }

    public void setName(String s) {
        this.name = s;
    }

    public void setTimezone(String s) {
        this.timezone = s;
    }

    public void setTimezoneId(int v) {
        this.timezoneId = v;
    }
}

