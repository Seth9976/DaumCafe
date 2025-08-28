package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

public final class b0 extends X implements a0 {
    @Override  // com.google.android.gms.internal.measurement.a0
    public final Bundle zza(Bundle bundle0) {
        Parcel parcel0 = this.a();
        Y.zza(parcel0, bundle0);
        Parcel parcel1 = this.b(parcel0, 1);
        Bundle bundle1 = (Bundle)Y.zza(parcel1, Bundle.CREATOR);
        parcel1.recycle();
        return bundle1;
    }
}

