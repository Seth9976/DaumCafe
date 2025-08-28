package net.daum.android.cafe.model.schedule;

public class ScheduleRequestBody {
    private boolean allDay;
    private int calendarId;
    private int categoryId;
    private String description;
    private String endTime;
    private String image;
    private String location;
    private String pushyn;
    private long scheduleId;
    private String startTime;
    private int timezoneId;
    private String title;

    private ScheduleRequestBody(int v, int v1, String s, String s1, String s2, boolean z, int v2, String s3, String s4, String s5, String s6) {
        super();
        this.image = "";
        this.pushyn = "N";
        this.calendarId = v;
        this.categoryId = v1;
        this.title = s;
        this.startTime = s1;
        this.endTime = s2;
        this.allDay = z;
        if(!z) {
            this.timezoneId = v2;
        }
        this.description = s3;
        this.image = s4;
        this.location = s5;
        this.pushyn = s6;
    }

    public static ScheduleRequestBody newInstance(int v, int v1, String s, String s1, String s2, boolean z, int v2, String s3, String s4, String s5, String s6) {
        return new ScheduleRequestBody(v, v1, s, s1, s2, z, v2, s3, s4, s5, s6);
    }

    public void setScheduleId(long v) {
        this.scheduleId = v;
    }
}

