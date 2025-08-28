package com.google.android.material.datepicker;

import O4.h;
import O4.j;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

public final class d extends BaseAdapter {
    public final Calendar b;
    public final int c;
    public final int d;

    public d() {
        super();
        Calendar calendar0 = G.d(null);
        this.b = calendar0;
        this.c = calendar0.getMaximum(7);
        this.d = calendar0.getFirstDayOfWeek();
    }

    public d(int v) {
        super();
        Calendar calendar0 = G.d(null);
        this.b = calendar0;
        this.c = calendar0.getMaximum(7);
        this.d = v;
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        return this.c;
    }

    public Integer getItem(int v) {
        int v1 = this.c;
        if(v >= v1) {
            return null;
        }
        int v2 = v + this.d;
        return (int)(v2 <= v1 ? v + this.d : v2 - v1);
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return this.getItem(v);
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return 0L;
    }

    @Override  // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        View view1 = (TextView)view0;
        if(view0 == null) {
            view1 = (TextView)LayoutInflater.from(viewGroup0.getContext()).inflate(h.mtrl_calendar_day_of_week, viewGroup0, false);
        }
        int v1 = v + this.d;
        int v2 = this.c;
        if(v1 > v2) {
            v1 -= v2;
        }
        this.b.set(7, v1);
        Configuration configuration0 = view1.getResources().getConfiguration();
        ((TextView)view1).setText(this.b.getDisplayName(7, 4, configuration0.locale));
        String s = viewGroup0.getContext().getString(j.mtrl_picker_day_of_week_column_header);
        Locale locale0 = Locale.getDefault();
        view1.setContentDescription(String.format(s, this.b.getDisplayName(7, 2, locale0)));
        return view1;
    }
}

