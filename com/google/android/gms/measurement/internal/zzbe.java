package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import androidx.compose.ui.contentcapture.a;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.s;
import v4.b;

public final class zzbe extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final String zza;
    public final zzaz zzb;
    public final String zzc;
    public final long zzd;

    static {
        zzbe.CREATOR = new B();
    }

    public zzbe(zzbe zzbe0, long v) {
        super();
        s.checkNotNull(zzbe0);
        this.zza = zzbe0.zza;
        this.zzb = zzbe0.zzb;
        this.zzc = zzbe0.zzc;
        this.zzd = v;
    }

    public zzbe(String s, zzaz zzaz0, String s1, long v) {
        super();
        this.zza = s;
        this.zzb = zzaz0;
        this.zzc = s1;
        this.zzd = v;
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = a.w("origin=", this.zzc, ",name=", this.zza, ",params=");
        stringBuilder0.append(String.valueOf(this.zzb));
        return stringBuilder0.toString();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeString(parcel0, 2, this.zza, false);
        b.writeParcelable(parcel0, 3, this.zzb, v, false);
        b.writeString(parcel0, 4, this.zzc, false);
        b.writeLong(parcel0, 5, this.zzd);
        b.finishObjectHeader(parcel0, v1);
    }
}

