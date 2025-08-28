package net.daum.android.cafe.model.schedule;

import net.daum.android.cafe.model.RequestResult;

public class ScheduleUpdateResult extends RequestResult {
    private long scheduleId;

    public ScheduleUpdateResult() {
        super();
    }

    public long getScheduleId() {
        return this.scheduleId;
    }
}

