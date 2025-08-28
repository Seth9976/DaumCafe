package net.daum.android.cafe.schedule.edit;

import A7.g;
import net.daum.android.cafe.model.schedule.ScheduleData;
import net.daum.android.cafe.model.schedule.ScheduleTimeZone;
import net.daum.android.cafe.model.schedule.ScheduleTimeZoneList;

public final class m implements g {
    public final q b;

    public m(q q0) {
        super();
        this.b = q0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((ScheduleTimeZoneList)object0));
    }

    public void accept(ScheduleTimeZoneList scheduleTimeZoneList0) {
        q q0 = this.b;
        ScheduleTimeZone scheduleTimeZone0 = q0.findAisaSeoul(scheduleTimeZoneList0.getTimezones());
        ScheduleData scheduleData0 = ScheduleData.getCurrentInstance(q0.getSelectedDate(), scheduleTimeZone0);
        q0.setScheduleData(scheduleData0);
        try {
            q0.b = (ScheduleData)scheduleData0.clone();
        }
        catch(CloneNotSupportedException unused_ex) {
            q0.b = scheduleData0;
        }
        q0.a.update(q0.f);
    }
}

