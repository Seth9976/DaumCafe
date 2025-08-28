package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.s;
import v4.b;

public final class zznb extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final String zza;
    public final long zzb;
    public final Long zzc;
    public final String zzd;
    public final String zze;
    public final Double zzf;

    static {
        zznb.CREATOR = new F5();
    }

    public zznb(int v, String s, long v1, Long long0, Float float0, String s1, String s2, Double double0) {
        super();
        this.b = v;
        this.zza = s;
        this.zzb = v1;
        this.zzc = long0;
        if(v == 1) {
            this.zzf = float0 == null ? null : float0.doubleValue();
        }
        else {
            this.zzf = double0;
        }
        this.zzd = s1;
        this.zze = s2;
    }

    public zznb(long v, Object object0, String s, String s1) {
        super();
        s.checkNotEmpty(s);
        this.b = 2;
        this.zza = s;
        this.zzb = v;
        this.zze = s1;
        if(object0 == null) {
            this.zzc = null;
            this.zzf = null;
            this.zzd = null;
            return;
        }
        if(object0 instanceof Long) {
            this.zzc = (Long)object0;
            this.zzf = null;
            this.zzd = null;
            return;
        }
        if(object0 instanceof String) {
            this.zzc = null;
            this.zzf = null;
            this.zzd = (String)object0;
            return;
        }
        if(!(object0 instanceof Double)) {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
        this.zzc = null;
        this.zzf = (Double)object0;
        this.zzd = null;
    }

    public zznb(E5 e50) {
        this(e50.d, e50.e, e50.c, e50.b);
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.b);
        b.writeString(parcel0, 2, this.zza, false);
        b.writeLong(parcel0, 3, this.zzb);
        b.writeLongObject(parcel0, 4, this.zzc, false);
        b.writeFloatObject(parcel0, 5, null, false);
        b.writeString(parcel0, 6, this.zzd, false);
        b.writeString(parcel0, 7, this.zze, false);
        b.writeDoubleObject(parcel0, 8, this.zzf, false);
        b.finishObjectHeader(parcel0, v1);
    }

    public final Object zza() {
        Object object0 = this.zzc;
        if(object0 != null) {
            return object0;
        }
        Object object1 = this.zzf;
        if(object1 != null) {
            return object1;
        }
        return this.zzd == null ? null : this.zzd;
    }
}

