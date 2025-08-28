package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

final class Month implements Parcelable, Comparable {
    public static final Parcelable.Creator CREATOR;
    public final Calendar b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final long g;
    public String h;

    static {
        Month.CREATOR = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public Month(Calendar calendar0) {
        super();
        calendar0.set(5, 1);
        Calendar calendar1 = G.b(calendar0);
        this.b = calendar1;
        this.c = calendar1.get(2);
        this.d = calendar1.get(1);
        this.e = calendar1.getMaximum(7);
        this.f = calendar1.getActualMaximum(5);
        this.g = calendar1.getTimeInMillis();
    }

    public static Month a(int v, int v1) {
        Calendar calendar0 = G.d(null);
        calendar0.set(1, v);
        calendar0.set(2, v1);
        return new Month(calendar0);
    }

    public static Month b(long v) {
        Calendar calendar0 = G.d(null);
        calendar0.setTimeInMillis(v);
        return new Month(calendar0);
    }

    public final String c() {
        if(this.h == null) {
            long v = this.b.getTimeInMillis();
            this.h = G.a("yMMMM", Locale.getDefault()).format(new Date(v));
        }
        return this.h;
    }

    public int compareTo(Month month0) {
        return this.b.compareTo(month0.b);
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((Month)object0));
    }

    public final int d(Month month0) {
        if(!(this.b instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return month0.c - this.c + (month0.d - this.d) * 12;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Month ? this.c == ((Month)object0).c && this.d == ((Month)object0).d : false;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, this.d});
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.d);
        parcel0.writeInt(this.c);
    }
}

