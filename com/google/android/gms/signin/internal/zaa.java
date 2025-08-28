package com.google.android.gms.signin.internal;

import L4.b;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public final class zaa extends AbstractSafeParcelable implements v {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final int c;
    public final Intent d;

    static {
        zaa.CREATOR = new b();
    }

    public zaa() {
        this(2, 0, null);
    }

    public zaa(int v, int v1, Intent intent0) {
        super();
        this.b = v;
        this.c = v1;
        this.d = intent0;
    }

    @Override  // com.google.android.gms.common.api.v
    public final Status getStatus() {
        return this.c == 0 ? Status.RESULT_SUCCESS : Status.RESULT_CANCELED;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = v4.b.beginObjectHeader(parcel0);
        v4.b.writeInt(parcel0, 1, this.b);
        v4.b.writeInt(parcel0, 2, this.c);
        v4.b.writeParcelable(parcel0, 3, this.d, v, false);
        v4.b.finishObjectHeader(parcel0, v1);
    }
}

