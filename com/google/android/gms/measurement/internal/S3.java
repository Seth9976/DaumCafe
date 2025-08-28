package com.google.android.gms.measurement.internal;

import android.os.Build.VERSION;
import android.util.SparseArray;
import java.util.List;

public final class s3 implements Runnable {
    public final o3 b;
    public final List c;

    public s3(o3 o30, List list0) {
        super();
        this.b = o30;
        this.c = list0;
    }

    @Override
    public final void run() {
        o3 o30 = this.b;
        o30.zzt();
        if(Build.VERSION.SDK_INT >= 30) {
            SparseArray sparseArray0 = o30.zzk().g();
            for(Object object0: this.c) {
                zzmh zzmh0 = (zzmh)object0;
                if(!sparseArray0.contains(zzmh0.zzc) || ((long)(((Long)sparseArray0.get(zzmh0.zzc)))) < zzmh0.zzb) {
                    o30.m().add(zzmh0);
                }
            }
            o30.l();
        }
    }
}

