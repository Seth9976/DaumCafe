package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.a;
import u4.f0;
import u4.m;

public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final int c;
    public final int d;
    public String e;
    public IBinder f;
    public Scope[] g;
    public Bundle h;
    public Account i;
    public Feature[] j;
    public Feature[] k;
    public final boolean l;
    public final int m;
    public boolean n;
    public final String o;
    public static final Scope[] p;
    public static final Feature[] q;

    static {
        GetServiceRequest.CREATOR = new f0();
        GetServiceRequest.p = new Scope[0];
        GetServiceRequest.q = new Feature[0];
    }

    public GetServiceRequest(int v, int v1, int v2, String s, IBinder iBinder0, Scope[] arr_scope, Bundle bundle0, Account account0, Feature[] arr_feature, Feature[] arr_feature1, boolean z, int v3, boolean z1, String s1) {
        super();
        if(arr_scope == null) {
            arr_scope = GetServiceRequest.p;
        }
        if(bundle0 == null) {
            bundle0 = new Bundle();
        }
        Feature[] arr_feature2 = GetServiceRequest.q;
        if(arr_feature == null) {
            arr_feature = arr_feature2;
        }
        if(arr_feature1 == null) {
            arr_feature1 = arr_feature2;
        }
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = "com.google.android.gms".equals(s) ? "com.google.android.gms" : s;
        if(v < 2) {
            this.i = iBinder0 == null ? null : a.getAccountBinderSafe(m.asInterface(iBinder0));
        }
        else {
            this.f = iBinder0;
            this.i = account0;
        }
        this.g = arr_scope;
        this.h = bundle0;
        this.j = arr_feature;
        this.k = arr_feature1;
        this.l = z;
        this.m = v3;
        this.n = z1;
        this.o = s1;
    }

    public Bundle getExtraArgs() {
        return this.h;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        f0.a(this, parcel0, v);
    }

    public final String zza() {
        return this.o;
    }
}

