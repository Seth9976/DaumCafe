package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;

public final class y implements AdapterView.OnItemClickListener {
    public final MaterialCalendarGridView b;
    public final A c;

    public y(A a0, MaterialCalendarGridView materialCalendarGridView0) {
        super();
        this.c = a0;
        this.b = materialCalendarGridView0;
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        MaterialCalendarGridView materialCalendarGridView0 = this.b;
        x x0 = materialCalendarGridView0.getAdapter();
        if(v >= x0.a() && v <= x0.b()) {
            long v2 = (long)materialCalendarGridView0.getAdapter().getItem(v);
            this.c.d.onDayClick(v2);
        }
    }
}

