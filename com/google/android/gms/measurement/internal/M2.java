package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.a0;
import com.google.android.gms.internal.measurement.b0;

public final class m2 implements Runnable {
    public final a0 b;
    public final i2 c;

    public m2(i2 i20, a0 a00, i2 i21) {
        super();
        this.b = a00;
        this.c = i20;
    }

    @Override
    public final void run() {
        D2 d20 = this.c.c.a;
        d20.zzl().zzt();
        Bundle bundle0 = new Bundle();
        bundle0.putString("package_name", this.c.b);
        try {
            if(((b0)this.b).zza(bundle0) == null) {
                d20.zzj().zzg().zza("Install Referrer Service returned a null response");
            }
        }
        catch(Exception exception0) {
            d20.zzj().zzg().zza("Exception occurred while retrieving the Install Referrer", exception0.getMessage());
        }
        d20.zzl().zzt();
        throw new IllegalStateException("Unexpected call on client side");
    }
}

