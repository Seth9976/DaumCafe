package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import u4.s;
import v4.b;

public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final long b;
    public final String c;
    public final String zza;
    public final int zzaa;
    public final long zzab;
    public final String zzac;
    public final String zzb;
    public final String zzc;
    public final String zzd;
    public final long zze;
    public final long zzf;
    public final String zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final long zzj;
    public final String zzk;
    public final long zzl;
    public final int zzm;
    public final boolean zzn;
    public final boolean zzo;
    public final String zzp;
    public final Boolean zzq;
    public final long zzr;
    public final List zzs;
    public final String zzt;
    public final String zzu;
    public final String zzv;
    public final boolean zzw;
    public final long zzx;
    public final int zzy;
    public final String zzz;

    static {
        zzo.CREATOR = new B5();
    }

    public zzo(String s, String s1, String s2, long v, String s3, long v1, long v2, String s4, boolean z, boolean z1, String s5, long v3, long v4, int v5, boolean z2, boolean z3, String s6, Boolean boolean0, long v6, List list0, String s7, String s8, String s9, boolean z4, long v7, int v8, String s10, int v9, long v10, String s11) {
        super();
        s.checkNotEmpty(s);
        this.zza = s;
        this.zzb = TextUtils.isEmpty(s1) ? null : s1;
        this.zzc = s2;
        this.zzj = v;
        this.zzd = s3;
        this.zze = v1;
        this.zzf = v2;
        this.zzg = s4;
        this.zzh = z;
        this.zzi = z1;
        this.zzk = s5;
        this.b = v3;
        this.zzl = v4;
        this.zzm = v5;
        this.zzn = z2;
        this.zzo = z3;
        this.zzp = s6;
        this.zzq = boolean0;
        this.zzr = v6;
        this.zzs = list0;
        this.c = null;
        this.zzt = s7;
        this.zzu = s8;
        this.zzv = s9;
        this.zzw = z4;
        this.zzx = v7;
        this.zzy = v8;
        this.zzz = s10;
        this.zzaa = v9;
        this.zzab = v10;
        this.zzac = s11;
    }

    public zzo(String s, String s1, String s2, String s3, long v, long v1, String s4, boolean z, boolean z1, long v2, String s5, long v3, long v4, int v5, boolean z2, boolean z3, String s6, Boolean boolean0, long v6, ArrayList arrayList0, String s7, String s8, String s9, String s10, boolean z4, long v7, int v8, String s11, int v9, long v10, String s12) {
        super();
        this.zza = s;
        this.zzb = s1;
        this.zzc = s2;
        this.zzj = v2;
        this.zzd = s3;
        this.zze = v;
        this.zzf = v1;
        this.zzg = s4;
        this.zzh = z;
        this.zzi = z1;
        this.zzk = s5;
        this.b = v3;
        this.zzl = v4;
        this.zzm = v5;
        this.zzn = z2;
        this.zzo = z3;
        this.zzp = s6;
        this.zzq = boolean0;
        this.zzr = v6;
        this.zzs = arrayList0;
        this.c = s7;
        this.zzt = s8;
        this.zzu = s9;
        this.zzv = s10;
        this.zzw = z4;
        this.zzx = v7;
        this.zzy = v8;
        this.zzz = s11;
        this.zzaa = v9;
        this.zzab = v10;
        this.zzac = s12;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeString(parcel0, 2, this.zza, false);
        b.writeString(parcel0, 3, this.zzb, false);
        b.writeString(parcel0, 4, this.zzc, false);
        b.writeString(parcel0, 5, this.zzd, false);
        b.writeLong(parcel0, 6, this.zze);
        b.writeLong(parcel0, 7, this.zzf);
        b.writeString(parcel0, 8, this.zzg, false);
        b.writeBoolean(parcel0, 9, this.zzh);
        b.writeBoolean(parcel0, 10, this.zzi);
        b.writeLong(parcel0, 11, this.zzj);
        b.writeString(parcel0, 12, this.zzk, false);
        b.writeLong(parcel0, 13, this.b);
        b.writeLong(parcel0, 14, this.zzl);
        b.writeInt(parcel0, 15, this.zzm);
        b.writeBoolean(parcel0, 16, this.zzn);
        b.writeBoolean(parcel0, 18, this.zzo);
        b.writeString(parcel0, 19, this.zzp, false);
        b.writeBooleanObject(parcel0, 21, this.zzq, false);
        b.writeLong(parcel0, 22, this.zzr);
        b.writeStringList(parcel0, 23, this.zzs, false);
        b.writeString(parcel0, 24, this.c, false);
        b.writeString(parcel0, 25, this.zzt, false);
        b.writeString(parcel0, 26, this.zzu, false);
        b.writeString(parcel0, 27, this.zzv, false);
        b.writeBoolean(parcel0, 28, this.zzw);
        b.writeLong(parcel0, 29, this.zzx);
        b.writeInt(parcel0, 30, this.zzy);
        b.writeString(parcel0, 0x1F, this.zzz, false);
        b.writeInt(parcel0, 0x20, this.zzaa);
        b.writeLong(parcel0, 34, this.zzab);
        b.writeString(parcel0, 35, this.zzac, false);
        b.finishObjectHeader(parcel0, v1);
    }
}

