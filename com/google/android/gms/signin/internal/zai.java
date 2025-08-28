package com.google.android.gms.signin.internal;

import L4.h;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zat;
import v4.b;

public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final zat c;

    static {
        zai.CREATOR = new h();
    }

    public zai(int v, zat zat0) {
        super();
        this.b = v;
        this.c = zat0;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.b);
        b.writeParcelable(parcel0, 2, this.c, v, false);
        b.finishObjectHeader(parcel0, v1);
    }
}

