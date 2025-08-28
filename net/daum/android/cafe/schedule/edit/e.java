package net.daum.android.cafe.schedule.edit;

import androidx.activity.G;

public final class e extends G {
    public final ScheduleEditActivity a;

    public e(ScheduleEditActivity scheduleEditActivity0) {
        this.a = scheduleEditActivity0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        this.a.j();
        this.a.s.onBackPressed();
    }
}

