package net.daum.android.cafe.model.schedule;

import android.content.res.Resources;
import fc.b;
import java.io.Serializable;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import net.daum.android.cafe.Z0;

public class ScheduleViewData implements Serializable {
    private ZonedDateTime endDateTime;
    private boolean finishEvent;
    private boolean firstDateOfList;
    private boolean lastDateOfList;
    private ScheduleData scheduleOriginal;
    private boolean showDateView;
    private ZonedDateTime startDateTime;
    private boolean viewAllDay;

    public ScheduleViewData(ScheduleData scheduleData0, ZonedDateTime zonedDateTime0, ZonedDateTime zonedDateTime1, boolean z) {
        super();
        this.scheduleOriginal = scheduleData0;
        this.startDateTime = zonedDateTime0;
        this.endDateTime = zonedDateTime1;
        this.finishEvent = z;
        this.viewAllDay = b.isAllDay(zonedDateTime0, zonedDateTime1);
    }

    public String getCategoryColor() {
        return this.scheduleOriginal.getCategory().getColor();
    }

    public int getCategoryId() {
        return this.scheduleOriginal.getCategory().getCategoryId();
    }

    public String getDateText() {
        return this.startDateTime.format(DateTimeFormatter.ofPattern("dd. EEEE", Locale.getDefault()));
    }

    public ScheduleData getScheduleOriginal() {
        return this.scheduleOriginal;
    }

    public String getTimeText(Resources resources0) {
        if(this.viewAllDay) {
            return resources0.getString(Z0.ScheduleDetailView_all_day_line_break);
        }
        return this.finishEvent ? resources0.getString(Z0.ScheduleDetailView_end_day) + "\n" + b.toStringHHMM(this.endDateTime) : b.toStringHHMM(this.startDateTime);
    }

    public ZonedDateTime getViewEndDateTime() {
        return this.endDateTime;
    }

    public ZonedDateTime getViewStartDateTime() {
        return this.startDateTime;
    }

    public boolean isFinishEvent() {
        return this.finishEvent;
    }

    public boolean isFirstDateOfList() {
        return this.firstDateOfList;
    }

    public boolean isLastDateOfList() {
        return this.lastDateOfList;
    }

    public boolean isShowDateView() {
        return this.showDateView;
    }

    public boolean isViewAllDay() {
        return this.viewAllDay;
    }

    public void setFirstDateOfList(boolean z) {
        this.firstDateOfList = z;
    }

    public void setLastDateOfList(boolean z) {
        this.lastDateOfList = z;
    }

    public void setShowDateView(boolean z) {
        this.showDateView = z;
    }

    public void setViewAllDay(boolean z) {
        this.viewAllDay = z;
    }
}

