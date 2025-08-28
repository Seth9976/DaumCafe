package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import kotlin.jvm.internal.z;
import s4.v;
import v4.b;

public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final boolean b;
    public final String c;
    public final int d;
    public final int e;

    static {
        zzq.CREATOR = new v();
    }

    public zzq(String s, int v, int v1, boolean z) {
        super();
        this.b = z;
        this.c = s;
        this.d = z.A(v) - 1;
        int v2 = 1;
        for(int v3 = 0; v3 < 3; ++v3) {
            int v4 = new int[]{1, 2, 3}[v3];
            if(v4 == 0) {
                throw null;
            }
            if(v4 - 1 == v1) {
                v2 = v4;
                break;
            }
        }
        this.e = v2 - 1;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeBoolean(parcel0, 1, this.b);
        b.writeString(parcel0, 2, this.c, false);
        b.writeInt(parcel0, 3, this.d);
        b.writeInt(parcel0, 4, this.e);
        b.finishObjectHeader(parcel0, v1);
    }

    public final String zza() {
        return this.c;
    }

    public final boolean zzb() {
        return this.b;
    }

    public final int zzc() {
        for(int v = 0; v < 3; ++v) {
            int v1 = new int[]{1, 2, 3}[v];
            if(v1 == 0) {
                throw null;
            }
            if(v1 - 1 == this.e) {
                return v1;
            }
        }
        return 1;
    }

    public final int zzd() {
        return z.A(this.d);
    }
}

