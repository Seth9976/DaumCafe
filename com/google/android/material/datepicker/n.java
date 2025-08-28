package com.google.android.material.datepicker;

import android.view.View.OnClickListener;
import android.view.View;

public final class n implements View.OnClickListener {
    public final MaterialCalendar b;

    public n(MaterialCalendar materialCalendar0) {
        super();
        this.b = materialCalendar0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        MaterialCalendar materialCalendar0 = this.b;
        CalendarSelector materialCalendar$CalendarSelector0 = materialCalendar0.g;
        CalendarSelector materialCalendar$CalendarSelector1 = CalendarSelector.YEAR;
        if(materialCalendar$CalendarSelector0 == materialCalendar$CalendarSelector1) {
            materialCalendar0.g(CalendarSelector.DAY);
            return;
        }
        if(materialCalendar$CalendarSelector0 == CalendarSelector.DAY) {
            materialCalendar0.g(materialCalendar$CalendarSelector1);
        }
    }
}

