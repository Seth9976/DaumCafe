package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.s;
import v4.b;

public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final String c;

    static {
        Scope.CREATOR = new B();
    }

    public Scope(int v, String s) {
        super();
        s.checkNotEmpty(s, "scopeUri must not be null or empty");
        this.b = v;
        this.c = s;
    }

    public Scope(String s) {
        this(1, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Scope ? this.c.equals(((Scope)object0).c) : false;
    }

    public String getScopeUri() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override
    public String toString() {
        return this.c;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.b);
        b.writeString(parcel0, 2, this.getScopeUri(), false);
        b.finishObjectHeader(parcel0, v1);
    }
}

