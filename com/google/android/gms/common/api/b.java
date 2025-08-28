package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import v4.a;

public final class B implements Parcelable.Creator {
    public B() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        int v1 = 0;
        String s = null;
        while(parcel0.dataPosition() < v) {
            int v2 = a.readHeader(parcel0);
            switch(((char)v2)) {
                case 1: {
                    v1 = a.readInt(parcel0, v2);
                    break;
                }
                case 2: {
                    s = a.createString(parcel0, v2);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v2);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new Scope(v1, s);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new Scope[v];
    }
}

