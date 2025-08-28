package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

public final class v0 extends X implements t0 {
    public v0(IBinder iBinder0) {
        super(iBinder0, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override  // com.google.android.gms.internal.measurement.t0
    public final void zza(Bundle bundle0) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, bundle0);
        this.c(parcel0, 1);
    }
}

