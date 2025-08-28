package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.M;
import v4.b;

public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final Account c;
    public final int d;
    public final GoogleSignInAccount e;

    static {
        zat.CREATOR = new M();
    }

    public zat(int v, Account account0, int v1, GoogleSignInAccount googleSignInAccount0) {
        super();
        this.b = v;
        this.c = account0;
        this.d = v1;
        this.e = googleSignInAccount0;
    }

    public zat(Account account0, int v, GoogleSignInAccount googleSignInAccount0) {
        this(2, account0, v, googleSignInAccount0);
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.b);
        b.writeParcelable(parcel0, 2, this.c, v, false);
        b.writeInt(parcel0, 3, this.d);
        b.writeParcelable(parcel0, 4, this.e, v, false);
        b.finishObjectHeader(parcel0, v1);
    }
}

