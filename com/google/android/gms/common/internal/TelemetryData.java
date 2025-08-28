package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import u4.z;
import v4.b;

public class TelemetryData extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public List c;

    static {
        TelemetryData.CREATOR = new z();
    }

    public TelemetryData(int v, List list0) {
        super();
        this.b = v;
        this.c = list0;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.b);
        b.writeTypedList(parcel0, 2, this.c, false);
        b.finishObjectHeader(parcel0, v1);
    }

    public final int zaa() {
        return this.b;
    }

    public final List zab() {
        return this.c;
    }

    public final void zac(MethodInvocation methodInvocation0) {
        if(this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(methodInvocation0);
    }
}

