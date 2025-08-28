package net.daum.android.cafe.schedule.edit;

import android.content.Intent;
import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.model.schedule.ScheduleCategory;

public final class t implements View.OnClickListener {
    public final ScheduleCategory b;
    public final u c;

    public t(u u0, ScheduleCategory scheduleCategory0) {
        super();
        this.c = u0;
        this.b = scheduleCategory0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        this.c.c.getClass();
        Intent intent0 = new Intent();
        intent0.putExtra("category", this.b);
        this.c.c.setResult(-1, intent0);
        this.c.c.finish();
    }
}

