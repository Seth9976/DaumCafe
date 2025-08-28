package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import v4.b;

public final class zzaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final Bundle zza;

    static {
        zzaj.CREATOR = new l();
    }

    public zzaj(Bundle bundle0) {
        super();
        this.zza = bundle0;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeBundle(parcel0, 1, this.zza, false);
        b.finishObjectHeader(parcel0, v1);
    }
}

