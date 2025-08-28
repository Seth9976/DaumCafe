package com.google.android.gms.measurement.internal;

public final class v3 implements Runnable {
    public final o3 b;
    public final String c;

    public v3(o3 o30, String s) {
        super();
        this.b = o30;
        this.c = s;
    }

    @Override
    public final void run() {
        o3 o30 = this.b;
        J1 j10 = o30.zzg();
        boolean z = j10.p != null && !j10.p.equals(this.c);
        j10.p = this.c;
        if(z) {
            o30.zzg().c();
        }
    }
}

