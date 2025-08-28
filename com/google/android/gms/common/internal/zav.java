package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.N;
import u4.m;
import u4.n;
import u4.r;
import v4.b;

public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final IBinder c;
    public final ConnectionResult d;
    public final boolean e;
    public final boolean f;

    static {
        zav.CREATOR = new N();
    }

    public zav(int v, IBinder iBinder0, ConnectionResult connectionResult0, boolean z, boolean z1) {
        super();
        this.b = v;
        this.c = iBinder0;
        this.d = connectionResult0;
        this.e = z;
        this.f = z1;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 == null) {
            return false;
        }
        if(this == object0) {
            return true;
        }
        return object0 instanceof zav ? this.d.equals(((zav)object0).d) && r.equal(this.zab(), ((zav)object0).zab()) : false;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.b);
        b.writeIBinder(parcel0, 2, this.c, false);
        b.writeParcelable(parcel0, 3, this.d, v, false);
        b.writeBoolean(parcel0, 4, this.e);
        b.writeBoolean(parcel0, 5, this.f);
        b.finishObjectHeader(parcel0, v1);
    }

    public final ConnectionResult zaa() {
        return this.d;
    }

    public final n zab() {
        return this.c == null ? null : m.asInterface(this.c);
    }

    public final boolean zac() {
        return this.e;
    }

    public final boolean zad() {
        return this.f;
    }
}

