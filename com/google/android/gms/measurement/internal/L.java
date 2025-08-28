package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import v4.a;

public final class l implements Parcelable.Creator {
    public l() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        Bundle bundle0 = null;
        while(parcel0.dataPosition() < v) {
            int v1 = a.readHeader(parcel0);
            if(((char)v1) == 1) {
                bundle0 = a.createBundle(parcel0, v1);
            }
            else {
                a.skipUnknownField(parcel0, v1);
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new zzaj(bundle0);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new zzaj[v];
    }
}

