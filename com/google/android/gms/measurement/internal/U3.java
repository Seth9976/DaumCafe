package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

public final class u3 implements Runnable {
    public final o3 b;
    public final Bundle c;
    public final long d;

    public u3(o3 o30, Bundle bundle0, long v) {
        super();
        this.b = o30;
        this.c = bundle0;
        this.d = v;
    }

    @Override
    public final void run() {
        o3 o30 = this.b;
        if(TextUtils.isEmpty(o30.zzg().zzae())) {
            o30.d(this.c, 0, this.d);
            return;
        }
        o30.zzj().zzv().zza("Using developer consent only; google app id found");
    }
}

