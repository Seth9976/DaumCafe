package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o4.b;
import p4.c;

public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final int c;
    public final Bundle d;

    static {
        GoogleSignInOptionsExtensionParcelable.CREATOR = new c();
    }

    public GoogleSignInOptionsExtensionParcelable(int v, int v1, Bundle bundle0) {
        super();
        this.b = v;
        this.c = v1;
        this.d = bundle0;
    }

    public GoogleSignInOptionsExtensionParcelable(b b0) {
        this(1, b0.a(), b0.c());
    }

    public int getType() {
        return this.c;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = v4.b.beginObjectHeader(parcel0);
        v4.b.writeInt(parcel0, 1, this.b);
        v4.b.writeInt(parcel0, 2, this.getType());
        v4.b.writeBundle(parcel0, 3, this.d, false);
        v4.b.finishObjectHeader(parcel0, v1);
    }
}

