package com.google.android.material.datepicker;

import D0.c;
import O4.h;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;

public final class x extends BaseAdapter {
    public final Month b;
    public c c;
    public final CalendarConstraints d;
    public static final int e;
    public static final int f;

    static {
        x.e = G.d(null).getMaximum(4);
        int v = G.d(null).getMaximum(5);
        x.f = G.d(null).getMaximum(7) + v - 1;
    }

    public x(Month month0, CalendarConstraints calendarConstraints0, DayViewDecorator dayViewDecorator0) {
        super();
        this.b = month0;
        this.d = calendarConstraints0;
        throw null;
    }

    public final int a() {
        int v = this.d.f;
        Month month0 = this.b;
        Calendar calendar0 = month0.b;
        int v1 = calendar0.get(7);
        if(v <= 0) {
            v = calendar0.getFirstDayOfWeek();
        }
        int v2 = v1 - v;
        return v2 >= 0 ? v2 : v2 + month0.e;
    }

    public final int b() {
        return this.a() + this.b.f - 1;
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        return x.f;
    }

    public Long getItem(int v) {
        if(v >= this.a() && v <= this.b()) {
            int v1 = this.a();
            Calendar calendar0 = G.b(this.b.b);
            calendar0.set(5, v - v1 + 1);
            return calendar0.getTimeInMillis();
        }
        return null;
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return this.getItem(v);
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return (long)(v / this.b.e);
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        return this.getView(v, view0, viewGroup0);
    }

    public TextView getView(int v, View view0, ViewGroup viewGroup0) {
        Context context0 = viewGroup0.getContext();
        if(this.c == null) {
            this.c = new c(context0, 10);
        }
        TextView textView0 = (TextView)view0;
        if(view0 == null) {
            textView0 = (TextView)LayoutInflater.from(viewGroup0.getContext()).inflate(h.mtrl_calendar_day, viewGroup0, false);
        }
        int v1 = v - this.a();
        if(v1 >= 0) {
            Month month0 = this.b;
            if(v1 < month0.f) {
                textView0.setTag(month0);
                textView0.setText(String.format(textView0.getResources().getConfiguration().locale, "%d", ((int)(v1 + 1))));
                textView0.setVisibility(0);
                textView0.setEnabled(true);
            }
            else {
                textView0.setVisibility(8);
                textView0.setEnabled(false);
            }
        }
        else {
            textView0.setVisibility(8);
            textView0.setEnabled(false);
        }
        if(this.getItem(v) == null) {
            return textView0;
        }
        textView0.getContext();
        G.c().getTimeInMillis();
        throw null;
    }

    @Override  // android.widget.BaseAdapter
    public boolean hasStableIds() {
        return true;
    }

    public void updateSelectedStates(MaterialCalendarGridView materialCalendarGridView0) {
        throw null;
    }
}

