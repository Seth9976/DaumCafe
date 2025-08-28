package com.google.android.gms.measurement.internal;

import android.os.Bundle;

public final class m4 implements Runnable {
    public final Bundle b;
    public final k4 c;
    public final k4 d;
    public final long e;
    public final j4 f;

    public m4(j4 j40, Bundle bundle0, k4 k40, k4 k41, long v) {
        super();
        this.b = bundle0;
        this.c = k40;
        this.d = k41;
        this.e = v;
        this.f = j40;
    }

    @Override
    public final void run() {
        Bundle bundle0 = this.b;
        if(bundle0 != null) {
            bundle0.remove("screen_name");
            bundle0.remove("screen_class");
        }
        Bundle bundle1 = this.f.zzq().h("screen_view", bundle0, null, false);
        this.f.d(this.c, this.d, this.e, true, bundle1);
    }
}

