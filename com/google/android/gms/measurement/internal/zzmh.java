package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import v4.b;

public final class zzmh extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final String zza;
    public final long zzb;
    public final int zzc;

    static {
        zzmh.CREATOR = new l5();
    }

    public zzmh(int v, String s, long v1) {
        super();
        this.zza = s;
        this.zzb = v1;
        this.zzc = v;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeString(parcel0, 1, this.zza, false);
        b.writeLong(parcel0, 2, this.zzb);
        b.writeInt(parcel0, 3, this.zzc);
        b.finishObjectHeader(parcel0, v1);
    }
}

