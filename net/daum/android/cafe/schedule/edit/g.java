package net.daum.android.cafe.schedule.edit;

import android.view.View.OnClickListener;
import android.view.View;

public final class g implements View.OnClickListener {
    public final ScheduleEditActivity b;

    public g(ScheduleEditActivity scheduleEditActivity0) {
        super();
        this.b = scheduleEditActivity0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        this.b.s.setImage(null);
    }
}

