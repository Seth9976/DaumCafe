package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u4.e0;
import v4.b;

public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final RootTelemetryConfiguration b;
    public final boolean c;
    public final boolean d;
    public final int[] e;
    public final int f;
    public final int[] g;

    static {
        ConnectionTelemetryConfiguration.CREATOR = new e0();
    }

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration0, boolean z, boolean z1, int[] arr_v, int v, int[] arr_v1) {
        super();
        this.b = rootTelemetryConfiguration0;
        this.c = z;
        this.d = z1;
        this.e = arr_v;
        this.f = v;
        this.g = arr_v1;
    }

    public int getMaxMethodInvocationsLogged() {
        return this.f;
    }

    public int[] getMethodInvocationMethodKeyAllowlist() {
        return this.e;
    }

    public int[] getMethodInvocationMethodKeyDisallowlist() {
        return this.g;
    }

    public boolean getMethodInvocationTelemetryEnabled() {
        return this.c;
    }

    public boolean getMethodTimingTelemetryEnabled() {
        return this.d;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeParcelable(parcel0, 1, this.b, v, false);
        b.writeBoolean(parcel0, 2, this.getMethodInvocationTelemetryEnabled());
        b.writeBoolean(parcel0, 3, this.getMethodTimingTelemetryEnabled());
        b.writeIntArray(parcel0, 4, this.getMethodInvocationMethodKeyAllowlist(), false);
        b.writeInt(parcel0, 5, this.getMaxMethodInvocationsLogged());
        b.writeIntArray(parcel0, 6, this.getMethodInvocationMethodKeyDisallowlist(), false);
        b.finishObjectHeader(parcel0, v1);
    }

    public final RootTelemetryConfiguration zza() {
        return this.b;
    }
}

