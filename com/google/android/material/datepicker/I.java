package com.google.android.material.datepicker;

public final class i implements p {
    public final MaterialCalendar a;

    public i(MaterialCalendar materialCalendar0) {
        super();
        this.a = materialCalendar0;
    }

    @Override  // com.google.android.material.datepicker.p
    public void onDayClick(long v) {
        MaterialCalendar materialCalendar0 = this.a;
        if(!materialCalendar0.d.getDateValidator().isValid(v)) {
            return;
        }
        materialCalendar0.getClass();
        throw null;
    }
}

