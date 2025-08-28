package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.L;
import v4.b;

public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final String g;
    public final String h;
    public final int i;
    public final int j;

    static {
        MethodInvocation.CREATOR = new L();
    }

    @Deprecated
    public MethodInvocation(int v, int v1, int v2, long v3, long v4, String s, String s1, int v5) {
        this(v, v1, v2, v3, v4, s, s1, v5, -1);
    }

    public MethodInvocation(int v, int v1, int v2, long v3, long v4, String s, String s1, int v5, int v6) {
        super();
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = v4;
        this.g = s;
        this.h = s1;
        this.i = v5;
        this.j = v6;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.b);
        b.writeInt(parcel0, 2, this.c);
        b.writeInt(parcel0, 3, this.d);
        b.writeLong(parcel0, 4, this.e);
        b.writeLong(parcel0, 5, this.f);
        b.writeString(parcel0, 6, this.g, false);
        b.writeString(parcel0, 7, this.h, false);
        b.writeInt(parcel0, 8, this.i);
        b.writeInt(parcel0, 9, this.j);
        b.finishObjectHeader(parcel0, v1);
    }
}

