package net.daum.android.cafe.model.schedule;

import java.io.Serializable;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class ScheduleTimeZoneList extends RequestResult implements Serializable {
    private List timezones;

    public ScheduleTimeZoneList() {
        super();
    }

    public List getTimezones() {
        return this.timezones;
    }
}

