package lc;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import kc.f;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.schedule.ScheduleCategory;
import vd.b;

public final class i implements DialogInterface.OnClickListener {
    public final b b;
    public final l c;

    public i(l l0, b b0) {
        super();
        this.c = l0;
        this.b = b0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        ScheduleCategory scheduleCategory0 = (ScheduleCategory)this.b.getItem(v);
        l l0 = this.c;
        if(scheduleCategory0.getName().equals(l0.a.getString(Z0.ScheduleListView_navigation_filter_all))) {
            scheduleCategory0.setName(l0.a.getString(Z0.ScheduleListView_navigation_filter_default));
        }
        l0.getClass();
        l0.i.setColor(scheduleCategory0.getColor());
        l0.j.setText(scheduleCategory0.getName());
        ((f)l0.s).setCategoryFilter(scheduleCategory0, l0.p.getCurrentItem());
        dialogInterface0.dismiss();
    }
}

