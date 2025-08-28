package nc;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.model.schedule.calendar.CalendarMonthData;
import net.daum.android.cafe.util.z0;

public final class b extends Q0 {
    public final CalendarMonthData b;
    public final Consumer c;
    public final AtomicInteger d;
    public final a e;

    public b(CalendarMonthData calendarMonthData0, Consumer consumer0) {
        super();
        this.d = new AtomicInteger(-2);
        this.e = new a(this);
        this.b = calendarMonthData0;
        this.c = consumer0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        int v = this.b.getThisMonthDays();
        return this.b.getWeekOffset() + v;
    }

    public int getViewHeight(Context context0) {
        Resources resources0 = context0.getResources();
        int v = resources0.getDimensionPixelSize(R0.schedule_calendar_weekday_height);
        int v1 = resources0.getDimensionPixelSize(R0.schedule_calendar_bottom_padding);
        int v2 = resources0.getDimensionPixelSize(R0.schedule_calendar_date_line_height);
        return this.b.getWeekLines() * v2 + v + v1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        CalendarMonthData calendarMonthData0 = this.b;
        if(v < calendarMonthData0.getWeekOffset()) {
            ((c)z10).clear();
            return;
        }
        if(v < calendarMonthData0.getWeekOffset() + calendarMonthData0.getThisMonthDays()) {
            ((c)z10).bind(calendarMonthData0.getDateViewState(v - calendarMonthData0.getWeekOffset()));
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_calendar_date, viewGroup0, false);
        if(z0.isTabletAndLandscape()) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
            viewGroup$LayoutParams0.height = viewGroup0.getHeight() / this.b.getWeekLines();
            view0.setLayoutParams(viewGroup$LayoutParams0);
        }
        return new c(view0, this.e);
    }

    public void selectTargetDate(LocalDate localDate0) {
        int v = localDate0.getDayOfMonth();
        this.b.setSelect(v - 1);
        this.notifyDataSetChanged();
    }

    public void updateCalendarData(List list0, int v) {
        int v1 = this.d.getAndSet(v);
        CalendarMonthData calendarMonthData0 = this.b;
        if(v == v1 && list0.equals(calendarMonthData0.getDateViewStateList())) {
            return;
        }
        calendarMonthData0.setDateViewStateList(list0);
        this.notifyDataSetChanged();
    }

    public void updateEmptyCalendar() {
        this.notifyDataSetChanged();
    }
}

