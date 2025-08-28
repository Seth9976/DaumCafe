package net.daum.android.cafe.schedule.list.view.calendar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import java.time.LocalDate;
import java.util.List;
import mc.d;
import mc.e;
import mc.f;
import net.daum.android.cafe.V0;

public class CafeCalendarWidget extends RelativeLayout implements e {
    public final d b;

    public CafeCalendarWidget(Context context0) {
        super(context0);
        View.inflate(context0, V0.view_calendar, this);
        this.b = new d(this);
    }

    public CafeCalendarWidget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        View.inflate(context0, V0.view_calendar, this);
        this.b = new d(this);
    }

    public CafeCalendarWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        View.inflate(context0, V0.view_calendar, this);
        this.b = new d(this);
    }

    @Override  // mc.e
    public void createCalendarPages(List list0, int v) {
        this.b.render(list0, v);
    }

    @Override  // mc.e
    public void selectTargetDate(LocalDate localDate0, int v) {
        this.b.selectTargetDate(localDate0, v);
    }

    @Override  // mc.e
    public void setViewEventListener(f f0) {
        this.b.setViewEventListener(f0);
    }

    public void showEmptyCalendarWithoutSchedule(int v) {
        this.b.showEmptyCalendarWithoutSchedule(v);
    }

    @Override  // mc.e
    public void syncScrollWithViewPager(ViewPager viewPager0) {
        this.b.syncScrollWithViewPager(viewPager0);
    }

    @Override  // mc.e
    public void updateCalendarPage(List list0, int v, int v1) {
        this.b.updateCalendar(list0, v, v1);
    }
}

