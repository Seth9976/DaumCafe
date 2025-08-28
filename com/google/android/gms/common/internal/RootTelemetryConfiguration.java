package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.W;
import v4.b;

public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final int f;

    static {
        RootTelemetryConfiguration.CREATOR = new W();
    }

    public RootTelemetryConfiguration(int v, boolean z, boolean z1, int v1, int v2) {
        super();
        this.b = v;
        this.c = z;
        this.d = z1;
        this.e = v1;
        this.f = v2;
    }

    public int getBatchPeriodMillis() {
        return this.e;
    }

    public int getMaxMethodInvocationsInBatch() {
        return this.f;
    }

    public boolean getMethodInvocationTelemetryEnabled() {
        return this.c;
    }

    public boolean getMethodTimingTelemetryEnabled() {
        return this.d;
    }

    public int getVersion() {
        return this.b;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.getVersion());
        b.writeBoolean(parcel0, 2, this.getMethodInvocationTelemetryEnabled());
        b.writeBoolean(parcel0, 3, this.getMethodTimingTelemetryEnabled());
        b.writeInt(parcel0, 4, this.getBatchPeriodMillis());
        b.writeInt(parcel0, 5, this.getMaxMethodInvocationsInBatch());
        b.finishObjectHeader(parcel0, v1);
    }
}

