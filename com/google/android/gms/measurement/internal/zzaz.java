package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Iterator;
import v4.b;

public final class zzaz extends AbstractSafeParcelable implements Iterable {
    public static final Parcelable.Creator CREATOR;
    public final Bundle b;

    static {
        zzaz.CREATOR = new z();
    }

    public zzaz(Bundle bundle0) {
        super();
        this.b = bundle0;
    }

    public final Double a() {
        return this.b.getDouble("value");
    }

    public final String b() {
        return this.b.getString("currency");
    }

    @Override
    public final Iterator iterator() {
        return new A(this);
    }

    @Override
    public final String toString() {
        return this.b.toString();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeBundle(parcel0, 2, this.zzb(), false);
        b.finishObjectHeader(parcel0, v1);
    }

    public final int zza() {
        return this.b.size();
    }

    public final Bundle zzb() {
        return new Bundle(this.b);
    }
}

