package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

public final class p3 implements Runnable {
    public final o3 b;
    public final AtomicReference c;

    public p3(o3 o30, AtomicReference atomicReference0) {
        super();
        this.b = o30;
        this.c = atomicReference0;
    }

    @Override
    public final void run() {
        Bundle bundle0 = this.b.zzk().zzi.zza();
        s4 s40 = this.b.zzo();
        if(bundle0 == null) {
            bundle0 = new Bundle();
        }
        s40.zzt();
        s40.zzu();
        zzo zzo0 = s40.j(false);
        s40.e(new w4(s40, this.c, zzo0, bundle0));
    }
}

