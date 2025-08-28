package com.google.android.material.datepicker;

public final class f implements Runnable {
    public final int b;
    public final MaterialCalendar c;

    public f(MaterialCalendar materialCalendar0, int v) {
        super();
        this.c = materialCalendar0;
        this.b = v;
    }

    @Override
    public void run() {
        this.c.j.smoothScrollToPosition(this.b);
    }
}

