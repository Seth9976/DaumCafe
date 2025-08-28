package com.google.android.gms.common;

import B4.a;
import B4.c;
import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s4.u;
import v4.b;

public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final Context e;
    public final boolean f;

    static {
        zzo.CREATOR = new u();
    }

    public zzo(String s, boolean z, boolean z1, IBinder iBinder0, boolean z2) {
        super();
        this.b = s;
        this.c = z;
        this.d = z1;
        this.e = (Context)c.unwrap(a.asInterface(iBinder0));
        this.f = z2;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeString(parcel0, 1, this.b, false);
        b.writeBoolean(parcel0, 2, this.c);
        b.writeBoolean(parcel0, 3, this.d);
        b.writeIBinder(parcel0, 4, ((IBinder)c.wrap(this.e)), false);
        b.writeBoolean(parcel0, 5, this.f);
        b.finishObjectHeader(parcel0, v1);
    }
}

