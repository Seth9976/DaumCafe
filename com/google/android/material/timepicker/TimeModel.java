package com.google.android.material.timepicker;

import O4.j;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.Arrays;

class TimeModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = null;
    public static final String NUMBER_FORMAT = "%d";
    public static final String ZERO_LEADING_NUMBER_FORMAT = "%02d";
    public final h b;
    public final h c;
    public final int d;
    public int e;
    public int f;
    public final int g;
    public int h;

    static {
        TimeModel.CREATOR = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public TimeModel() {
        this(0);
    }

    public TimeModel(int v) {
        this(0, 0, 10, v);
    }

    public TimeModel(int v, int v1, int v2, int v3) {
        super();
        this.e = v;
        this.f = v1;
        this.g = v2;
        this.d = v3;
        int v4 = 12;
        this.h = v < 12 ? 0 : 1;
        this.b = new h(59);
        if(v3 == 1) {
            v4 = 23;
        }
        this.c = new h(v4);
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
        return object0 instanceof TimeModel ? this.e == ((TimeModel)object0).e && this.f == ((TimeModel)object0).f && this.d == ((TimeModel)object0).d && this.g == ((TimeModel)object0).g : false;
    }

    public static String formatText(Resources resources0, CharSequence charSequence0) {
        return TimeModel.formatText(resources0, charSequence0, "%02d");
    }

    public static String formatText(Resources resources0, CharSequence charSequence0, String s) {
        try {
            return String.format(resources0.getConfiguration().locale, s, Integer.parseInt(String.valueOf(charSequence0)));
        }
        catch(NumberFormatException unused_ex) {
            return null;
        }
    }

    public int getHourContentDescriptionResId() {
        return this.d == 1 ? j.material_hour_24h_suffix : j.material_hour_suffix;
    }

    public int getHourForDisplay() {
        if(this.d == 1) {
            return this.e % 24;
        }
        int v = this.e;
        if(v % 12 == 0) {
            return 12;
        }
        return this.h == 1 ? v - 12 : v;
    }

    public h getHourInputValidator() {
        return this.c;
    }

    public h getMinuteInputValidator() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.d, this.e, this.f, this.g});
    }

    public void setHour(int v) {
        int v1 = 12;
        if(this.d == 1) {
            this.e = v;
            return;
        }
        if(this.h != 1) {
            v1 = 0;
        }
        this.e = v % 12 + v1;
    }

    public void setHourOfDay(int v) {
        this.h = v < 12 ? 0 : 1;
        this.e = v;
    }

    public void setMinute(int v) {
        this.f = v % 60;
    }

    public void setPeriod(int v) {
        if(v != this.h) {
            this.h = v;
            int v1 = this.e;
            if(v1 < 12 && v == 1) {
                this.e = v1 + 12;
                return;
            }
            if(v1 >= 12 && v == 0) {
                this.e = v1 - 12;
            }
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.e);
        parcel0.writeInt(this.f);
        parcel0.writeInt(this.g);
        parcel0.writeInt(this.d);
    }
}

