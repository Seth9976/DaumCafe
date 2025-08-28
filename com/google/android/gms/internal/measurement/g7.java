package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

public final class g7 extends m {
    public final Callable d;

    public g7(String s, Callable callable0) {
        super(s);
        this.d = callable0;
    }

    @Override  // com.google.android.gms.internal.measurement.m
    public final r zza(V2 v20, List list0) {
        try {
            return G3.zza(this.d.call());
        }
        catch(Exception unused_ex) {
            return r.zzc;
        }
    }
}

