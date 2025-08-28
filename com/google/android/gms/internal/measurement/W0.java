package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

public abstract class w0 extends Z implements t0 {
    public w0() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override  // com.google.android.gms.internal.measurement.Z
    public final boolean a(int v, Parcel parcel0, Parcel parcel1) {
        if(v == 1) {
            Bundle bundle0 = (Bundle)Y.zza(parcel0, Bundle.CREATOR);
            Y.zzb(parcel0);
            this.zza(bundle0);
            parcel1.writeNoException();
            return true;
        }
        return false;
    }

    @Override  // com.google.android.gms.internal.measurement.t0
    public abstract void zza(Bundle arg1);
}

