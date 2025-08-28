package com.google.android.material.badge;

import R4.c;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.Locale;

public final class BadgeState.State implements Parcelable {
    public Integer A;
    public Integer B;
    public Integer C;
    public static final Parcelable.Creator CREATOR;
    public Integer D;
    public Boolean E;
    public int b;
    public Integer c;
    public Integer d;
    public Integer e;
    public Integer f;
    public Integer g;
    public Integer h;
    public Integer i;
    public int j;
    public String k;
    public int l;
    public int m;
    public int n;
    public Locale o;
    public CharSequence p;
    public CharSequence q;
    public int r;
    public int s;
    public Integer t;
    public Boolean u;
    public Integer v;
    public Integer w;
    public Integer x;
    public Integer y;
    public Integer z;

    static {
        BadgeState.State.CREATOR = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public BadgeState.State() {
        super();
        this.j = 0xFF;
        this.l = -2;
        this.m = -2;
        this.n = -2;
        this.u = Boolean.TRUE;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.b);
        parcel0.writeSerializable(this.c);
        parcel0.writeSerializable(this.d);
        parcel0.writeSerializable(this.e);
        parcel0.writeSerializable(this.f);
        parcel0.writeSerializable(this.g);
        parcel0.writeSerializable(this.h);
        parcel0.writeSerializable(this.i);
        parcel0.writeInt(this.j);
        parcel0.writeString(this.k);
        parcel0.writeInt(this.l);
        parcel0.writeInt(this.m);
        parcel0.writeInt(this.n);
        String s = null;
        parcel0.writeString((this.p == null ? null : this.p.toString()));
        CharSequence charSequence0 = this.q;
        if(charSequence0 != null) {
            s = charSequence0.toString();
        }
        parcel0.writeString(s);
        parcel0.writeInt(this.r);
        parcel0.writeSerializable(this.t);
        parcel0.writeSerializable(this.v);
        parcel0.writeSerializable(this.w);
        parcel0.writeSerializable(this.x);
        parcel0.writeSerializable(this.y);
        parcel0.writeSerializable(this.z);
        parcel0.writeSerializable(this.A);
        parcel0.writeSerializable(this.D);
        parcel0.writeSerializable(this.B);
        parcel0.writeSerializable(this.C);
        parcel0.writeSerializable(this.u);
        parcel0.writeSerializable(this.o);
        parcel0.writeSerializable(this.E);
    }
}

