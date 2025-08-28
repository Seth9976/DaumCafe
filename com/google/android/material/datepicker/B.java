package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.Calendar;
import java.util.Objects;

public final class b {
    public long a;
    public long b;
    public Long c;
    public int d;
    public DateValidator e;
    public static final long f;
    public static final long g;

    static {
        Month month0 = Month.a(1900, 0);
        Calendar calendar0 = G.d(null);
        calendar0.setTimeInMillis(month0.g);
        b.f = G.b(calendar0).getTimeInMillis();
        Month month1 = Month.a(2100, 11);
        Calendar calendar1 = G.d(null);
        calendar1.setTimeInMillis(month1.g);
        b.g = G.b(calendar1).getTimeInMillis();
    }

    public b() {
        super();
        this.a = b.f;
        this.b = b.g;
        this.e = DateValidatorPointForward.from(0x8000000000000000L);
    }

    public CalendarConstraints build() {
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.e);
        Month month0 = Month.b(this.a);
        Month month1 = Month.b(this.b);
        Parcelable parcelable0 = bundle0.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        return this.c == null ? new CalendarConstraints(month0, month1, ((DateValidator)parcelable0), null, this.d) : new CalendarConstraints(month0, month1, ((DateValidator)parcelable0), Month.b(((long)this.c)), this.d);
    }

    public b setEnd(long v) {
        this.b = v;
        return this;
    }

    public b setFirstDayOfWeek(int v) {
        this.d = v;
        return this;
    }

    public b setOpenAt(long v) {
        this.c = v;
        return this;
    }

    public b setStart(long v) {
        this.a = v;
        return this;
    }

    public b setValidator(DateValidator calendarConstraints$DateValidator0) {
        Objects.requireNonNull(calendarConstraints$DateValidator0, "validator cannot be null");
        this.e = calendarConstraints$DateValidator0;
        return this;
    }
}

