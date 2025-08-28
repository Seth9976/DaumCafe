package net.daum.android.cafe.model.schedule;

import fc.b;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class ScheduleData implements Serializable, Cloneable {
    public static final String DEFAULT_TIME_ZONE = "Asia/Seoul";
    private boolean allDay;
    private ScheduleCategory category;
    private String description;
    private String endTime;
    private String image;
    private String location;
    private long scheduleId;
    private String startTime;
    private ScheduleTimeZone timeZone;
    private String title;

    public ScheduleData() {
        super();
        this.image = "";
    }

    @Override
    public Object clone() {
        return super.clone();
    }

    public ScheduleCategory getCategory() {
        return this.category;
    }

    public static ScheduleData getCurrentInstance(LocalDate localDate0, ScheduleTimeZone scheduleTimeZone0) {
        ScheduleData scheduleData0 = new ScheduleData();
        scheduleData0.setTitle("");
        scheduleData0.setAllday(false);
        scheduleData0.setTimeZone(scheduleTimeZone0);
        ZonedDateTime zonedDateTime0 = ScheduleData.getStartZonedDateTime(localDate0, scheduleData0);
        DateTimeFormatter dateTimeFormatter0 = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        String s = zonedDateTime0.format(dateTimeFormatter0);
        String s1 = zonedDateTime0.plusHours(1L).format(dateTimeFormatter0);
        scheduleData0.setStartTime(s);
        scheduleData0.setEndTime(s1);
        scheduleData0.setDescription("");
        scheduleData0.setImage("");
        scheduleData0.setLocation("");
        return scheduleData0;
    }

    public String getDescription() {
        return this.description;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getImage() {
        return this.image;
    }

    public String getLocation() {
        return this.location;
    }

    public long getScheduleId() {
        return this.scheduleId;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public static ZonedDateTime getStartZonedDateTime(LocalDate localDate0, ScheduleData scheduleData0) {
        return ZonedDateTime.of(localDate0, b.getNextHour(), ZoneId.of(scheduleData0.getTimeZone().getTimezone()));
    }

    public ScheduleTimeZone getTimeZone() {
        return this.timeZone;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isAllday() {
        return this.allDay;
    }

    public void setAllday(boolean z) {
        this.allDay = z;
    }

    public void setCategory(ScheduleCategory scheduleCategory0) {
        this.category = scheduleCategory0;
    }

    public void setDescription(String s) {
        this.description = s;
    }

    public void setEndTime(String s) {
        this.endTime = s;
    }

    public void setImage(String s) {
        this.image = s;
    }

    public void setLocation(String s) {
        this.location = s;
    }

    public void setStartTime(String s) {
        this.startTime = s;
    }

    public void setTimeZone(ScheduleTimeZone scheduleTimeZone0) {
        this.timeZone = scheduleTimeZone0;
    }

    public void setTitle(String s) {
        this.title = s;
    }
}

