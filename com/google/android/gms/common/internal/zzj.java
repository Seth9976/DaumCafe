package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.d0;
import v4.b;

public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public Bundle b;
    public Feature[] c;
    public int d;
    public ConnectionTelemetryConfiguration e;

    static {
        zzj.CREATOR = new d0();
    }

    public zzj() {
        super();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeBundle(parcel0, 1, this.b, false);
        b.writeTypedArray(parcel0, 2, this.c, v, false);
        b.writeInt(parcel0, 3, this.d);
        b.writeParcelable(parcel0, 4, this.e, v, false);
        b.finishObjectHeader(parcel0, v1);
    }
}

