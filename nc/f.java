package nc;

import L1.a;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import lc.k;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.model.schedule.calendar.CalendarMonthData;

public final class f extends a {
    public mc.f d;
    public final ArrayList e;
    public final HashMap f;
    public final AtomicBoolean g;
    public int h;
    public final e i;

    public f() {
        super();
        this.e = new ArrayList();
        this.f = new HashMap();
        this.g = new AtomicBoolean(true);
        this.i = new e(this);
    }

    public final String c(int v) {
        LocalDate localDate0 = ((CalendarMonthData)this.e.get(v)).getDate();
        return String.format("%d%d", localDate0.getYear(), localDate0.getMonthValue());
    }

    @Override  // L1.a
    public void destroyItem(ViewGroup viewGroup0, int v, Object object0) {
        String s = this.c(v);
        this.f.remove(s);
        viewGroup0.removeView(((View)object0));
    }

    @Override  // L1.a
    public int getCount() {
        return this.e.size();
    }

    public d getCurrentPageHolder(int v) {
        String s = this.c(v);
        return (d)this.f.get(s);
    }

    public LocalDate getLocalDateTime(int v) {
        return ((CalendarMonthData)this.e.get(v)).getDate();
    }

    @Override  // L1.a
    public Object instantiateItem(ViewGroup viewGroup0, int v) {
        d d0;
        CalendarMonthData calendarMonthData0 = (CalendarMonthData)this.e.get(v);
        String s = this.c(v);
        HashMap hashMap0 = this.f;
        if(hashMap0.containsKey(s)) {
            d0 = (d)hashMap0.get(s);
        }
        else {
            d d1 = new d();
            Context context0 = viewGroup0.getContext();
            RecyclerView recyclerView0 = new RecyclerView(context0);
            Resources resources0 = context0.getResources();
            int v1 = resources0.getDimensionPixelSize(R0.schedule_calendar_side_padding);
            recyclerView0.setPadding(v1, 0, v1, resources0.getDimensionPixelSize(R0.schedule_calendar_bottom_padding));
            recyclerView0.setLayoutManager(new GridLayoutManager(context0, 7));
            d1.setViews(recyclerView0, new b(calendarMonthData0, this.i));
            hashMap0.put(s, d1);
            d0 = d1;
        }
        if(v == this.h && this.g.getAndSet(false) && this.d != null) {
            Context context1 = d0.getView().getContext();
            Resources resources1 = context1.getResources();
            ((k)this.d).updateAppBarHeight(resources1.getDimensionPixelSize(R0.schedule_navigation_bar_height), d0.getViewHeight(context1));
        }
        viewGroup0.addView(d0.getView());
        return d0.getView();
    }

    @Override  // L1.a
    public boolean isViewFromObject(View view0, Object object0) {
        return view0 == object0;
    }

    public void setCalendarEventListener(mc.f f0) {
        this.d = f0;
    }

    public void setCurrentCalendars(List list0, int v) {
        this.h = v;
        this.e.addAll(list0);
        this.notifyDataSetChanged();
    }

    public void updateCalendar(List list0, int v, int v1) {
        String s = this.c(v1);
        d d0 = (d)this.f.get(s);
        if(d0 != null) {
            d0.updateCalendarData(list0, v);
        }
    }

    public void updateEmptyCalendar(int v) {
        String s = this.c(v);
        d d0 = (d)this.f.get(s);
        if(d0 != null) {
            d0.updateEmptyCalendar();
        }
    }
}

