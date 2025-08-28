package net.daum.android.cafe.schedule.edit;

import A7.g;
import net.daum.android.cafe.model.schedule.ScheduleUpdateResult;

public final class o implements g {
    public final q b;

    public o(q q0) {
        super();
        this.b = q0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((ScheduleUpdateResult)object0));
    }

    public void accept(ScheduleUpdateResult scheduleUpdateResult0) {
        this.b.a.updateList((this.b.g == Mode.Edit ? this.b.f.getScheduleId() : scheduleUpdateResult0.getScheduleId()));
    }
}

