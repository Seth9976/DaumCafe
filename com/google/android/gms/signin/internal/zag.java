package com.google.android.gms.signin.internal;

import L4.g;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import v4.b;

public final class zag extends AbstractSafeParcelable implements v {
    public static final Parcelable.Creator CREATOR;
    public final List b;
    public final String c;

    static {
        zag.CREATOR = new g();
    }

    public zag(List list0, String s) {
        super();
        this.b = list0;
        this.c = s;
    }

    @Override  // com.google.android.gms.common.api.v
    public final Status getStatus() {
        return this.c == null ? Status.RESULT_CANCELED : Status.RESULT_SUCCESS;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeStringList(parcel0, 1, this.b, false);
        b.writeString(parcel0, 2, this.c, false);
        b.finishObjectHeader(parcel0, v1);
    }
}

