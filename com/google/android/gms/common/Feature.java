package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import s4.n;
import u4.q;
import u4.r;
import v4.b;

public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final String b;
    public final int c;
    public final long d;

    static {
        Feature.CREATOR = new n();
    }

    public Feature(String s, int v, long v1) {
        super();
        this.b = s;
        this.c = v;
        this.d = v1;
    }

    public Feature(String s, long v) {
        super();
        this.b = s;
        this.d = v;
        this.c = -1;
    }

    // 去混淆评级： 低(30)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Feature && (this.getName() != null && this.getName().equals(((Feature)object0).getName()) || this.getName() == null && ((Feature)object0).getName() == null) && this.getVersion() == ((Feature)object0).getVersion();
    }

    public String getName() {
        return this.b;
    }

    public long getVersion() {
        return this.d == -1L ? ((long)this.c) : this.d;
    }

    @Override
    public final int hashCode() {
        return r.hashCode(new Object[]{this.getName(), this.getVersion()});
    }

    @Override
    public final String toString() {
        q q0 = r.toStringHelper(this);
        q0.add("name", this.getName());
        q0.add("version", this.getVersion());
        return q0.toString();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeString(parcel0, 1, this.getName(), false);
        b.writeInt(parcel0, 2, this.c);
        b.writeLong(parcel0, 3, this.getVersion());
        b.finishObjectHeader(parcel0, v1);
    }
}

