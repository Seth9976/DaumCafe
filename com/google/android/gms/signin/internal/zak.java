package com.google.android.gms.signin.internal;

import L4.i;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;
import v4.b;

public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final ConnectionResult c;
    public final zav d;

    static {
        zak.CREATOR = new i();
    }

    public zak(int v, ConnectionResult connectionResult0, zav zav0) {
        super();
        this.b = v;
        this.c = connectionResult0;
        this.d = zav0;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.b);
        b.writeParcelable(parcel0, 2, this.c, v, false);
        b.writeParcelable(parcel0, 3, this.d, v, false);
        b.finishObjectHeader(parcel0, v1);
    }

    public final ConnectionResult zaa() {
        return this.c;
    }

    public final zav zab() {
        return this.d;
    }
}

