package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.core.util.f;
import java.util.Arrays;
import java.util.Objects;

public final class CalendarConstraints implements Parcelable {
    public interface DateValidator extends Parcelable {
        boolean isValid(long arg1);
    }

    public static final Parcelable.Creator CREATOR;
    public final Month b;
    public final Month c;
    public final DateValidator d;
    public final Month e;
    public final int f;
    public final int g;
    public final int h;

    static {
        CalendarConstraints.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public CalendarConstraints(Month month0, Month month1, DateValidator calendarConstraints$DateValidator0, Month month2, int v) {
        super();
        Objects.requireNonNull(month0, "start cannot be null");
        Objects.requireNonNull(month1, "end cannot be null");
        Objects.requireNonNull(calendarConstraints$DateValidator0, "validator cannot be null");
        this.b = month0;
        this.c = month1;
        this.e = month2;
        this.f = v;
        this.d = calendarConstraints$DateValidator0;
        if(month2 != null && month0.compareTo(month2) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if(month2 != null && month2.compareTo(month1) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if(v < 0 || v > G.d(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.h = month0.d(month1) + 1;
        this.g = month1.d - month0.d + 1;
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
        return object0 instanceof CalendarConstraints ? this.b.equals(((CalendarConstraints)object0).b) && this.c.equals(((CalendarConstraints)object0).c) && f.equals(this.e, ((CalendarConstraints)object0).e) && this.f == ((CalendarConstraints)object0).f && this.d.equals(((CalendarConstraints)object0).d) : false;
    }

    public DateValidator getDateValidator() {
        return this.d;
    }

    public long getEndMs() {
        return this.c.g;
    }

    public Long getOpenAtMs() {
        return this.e == null ? null : this.e.g;
    }

    public long getStartMs() {
        return this.b.g;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c, this.e, this.f, this.d});
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeParcelable(this.b, 0);
        parcel0.writeParcelable(this.c, 0);
        parcel0.writeParcelable(this.e, 0);
        parcel0.writeParcelable(this.d, 0);
        parcel0.writeInt(this.f);
    }
}

