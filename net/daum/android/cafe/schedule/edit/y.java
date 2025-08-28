package net.daum.android.cafe.schedule.edit;

import Ib.H2;
import androidx.recyclerview.widget.z1;
import fc.b;
import net.daum.android.cafe.activity.search.suggest.j;
import net.daum.android.cafe.model.schedule.ScheduleTimeZone;

public final class y extends z1 {
    public final H2 b;
    public final ScheduleEditSelectTimeZoneActivity c;

    public y(ScheduleEditSelectTimeZoneActivity scheduleEditSelectTimeZoneActivity0, H2 h20) {
        this.c = scheduleEditSelectTimeZoneActivity0;
        super(h20.getRoot());
        this.b = h20;
    }

    public void render(ScheduleTimeZone scheduleTimeZone0) {
        this.b.vCheck.setVisibility((scheduleTimeZone0.getTimezone().equals(this.c.v) ? 0 : 8));
        String s = b.toStringLocale(scheduleTimeZone0);
        this.b.tvName.setText(s);
        this.b.getRoot().setOnClickListener(new j(3, this, scheduleTimeZone0));
    }
}

