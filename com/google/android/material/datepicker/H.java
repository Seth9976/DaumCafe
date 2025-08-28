package com.google.android.material.datepicker;

import android.content.Context;
import androidx.recyclerview.widget.v1;

public final class h extends E {
    public final int a;
    public final MaterialCalendar b;

    public h(MaterialCalendar materialCalendar0, Context context0, int v, int v1) {
        this.b = materialCalendar0;
        this.a = v1;
        super(context0, v, false);
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(v1 v10, int[] arr_v) {
        MaterialCalendar materialCalendar0 = this.b;
        if(this.a == 0) {
            arr_v[0] = materialCalendar0.j.getWidth();
            arr_v[1] = materialCalendar0.j.getWidth();
            return;
        }
        arr_v[0] = materialCalendar0.j.getHeight();
        arr_v[1] = materialCalendar0.j.getHeight();
    }
}

