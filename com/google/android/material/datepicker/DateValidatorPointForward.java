package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import java.util.Arrays;

public class DateValidatorPointForward implements DateValidator {
    public static final Parcelable.Creator CREATOR;
    public final long b;

    static {
        DateValidatorPointForward.CREATOR = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public DateValidatorPointForward(long v) {
        super();
        this.b = v;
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
        return object0 instanceof DateValidatorPointForward ? this.b == ((DateValidatorPointForward)object0).b : false;
    }

    public static DateValidatorPointForward from(long v) {
        return new DateValidatorPointForward(v);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.b});
    }

    @Override  // com.google.android.material.datepicker.CalendarConstraints$DateValidator
    public boolean isValid(long v) {
        return v >= this.b;
    }

    public static DateValidatorPointForward now() {
        return DateValidatorPointForward.from(G.c().getTimeInMillis());
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeLong(this.b);
    }
}

