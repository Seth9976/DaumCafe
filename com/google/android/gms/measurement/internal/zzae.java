package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.s;
import v4.b;

public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public String zza;
    public String zzb;
    public zznb zzc;
    public long zzd;
    public boolean zze;
    public String zzf;
    public zzbe zzg;
    public long zzh;
    public zzbe zzi;
    public long zzj;
    public zzbe zzk;

    static {
        zzae.CREATOR = new f();
    }

    public zzae(zzae zzae0) {
        super();
        s.checkNotNull(zzae0);
        this.zza = zzae0.zza;
        this.zzb = zzae0.zzb;
        this.zzc = zzae0.zzc;
        this.zzd = zzae0.zzd;
        this.zze = zzae0.zze;
        this.zzf = zzae0.zzf;
        this.zzg = zzae0.zzg;
        this.zzh = zzae0.zzh;
        this.zzi = zzae0.zzi;
        this.zzj = zzae0.zzj;
        this.zzk = zzae0.zzk;
    }

    public zzae(String s, String s1, zznb zznb0, long v, boolean z, String s2, zzbe zzbe0, long v1, zzbe zzbe1, long v2, zzbe zzbe2) {
        super();
        this.zza = s;
        this.zzb = s1;
        this.zzc = zznb0;
        this.zzd = v;
        this.zze = z;
        this.zzf = s2;
        this.zzg = zzbe0;
        this.zzh = v1;
        this.zzi = zzbe1;
        this.zzj = v2;
        this.zzk = zzbe2;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeString(parcel0, 2, this.zza, false);
        b.writeString(parcel0, 3, this.zzb, false);
        b.writeParcelable(parcel0, 4, this.zzc, v, false);
        b.writeLong(parcel0, 5, this.zzd);
        b.writeBoolean(parcel0, 6, this.zze);
        b.writeString(parcel0, 7, this.zzf, false);
        b.writeParcelable(parcel0, 8, this.zzg, v, false);
        b.writeLong(parcel0, 9, this.zzh);
        b.writeParcelable(parcel0, 10, this.zzi, v, false);
        b.writeLong(parcel0, 11, this.zzj);
        b.writeParcelable(parcel0, 12, this.zzk, v, false);
        b.finishObjectHeader(parcel0, v1);
    }
}

