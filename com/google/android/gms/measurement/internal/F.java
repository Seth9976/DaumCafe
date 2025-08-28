package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import v4.a;

public final class f implements Parcelable.Creator {
    public f() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        String s = null;
        String s1 = null;
        zznb zznb0 = null;
        String s2 = null;
        zzbe zzbe0 = null;
        zzbe zzbe1 = null;
        zzbe zzbe2 = null;
        long v1 = 0L;
        long v2 = 0L;
        long v3 = 0L;
        boolean z = false;
        while(parcel0.dataPosition() < v) {
            int v4 = a.readHeader(parcel0);
            switch(((char)v4)) {
                case 2: {
                    s = a.createString(parcel0, v4);
                    break;
                }
                case 3: {
                    s1 = a.createString(parcel0, v4);
                    break;
                }
                case 4: {
                    zznb0 = (zznb)a.createParcelable(parcel0, v4, zznb.CREATOR);
                    break;
                }
                case 5: {
                    v1 = a.readLong(parcel0, v4);
                    break;
                }
                case 6: {
                    z = a.readBoolean(parcel0, v4);
                    break;
                }
                case 7: {
                    s2 = a.createString(parcel0, v4);
                    break;
                }
                case 8: {
                    zzbe0 = (zzbe)a.createParcelable(parcel0, v4, zzbe.CREATOR);
                    break;
                }
                case 9: {
                    v2 = a.readLong(parcel0, v4);
                    break;
                }
                case 10: {
                    zzbe1 = (zzbe)a.createParcelable(parcel0, v4, zzbe.CREATOR);
                    break;
                }
                case 11: {
                    v3 = a.readLong(parcel0, v4);
                    break;
                }
                case 12: {
                    zzbe2 = (zzbe)a.createParcelable(parcel0, v4, zzbe.CREATOR);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v4);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new zzae(s, s1, zznb0, v1, z, s2, zzbe0, v2, zzbe1, v3, zzbe2);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new zzae[v];
    }
}

