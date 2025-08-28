package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.concurrent.Callable;

public final class z4 {
    public final HashMap a;

    public z4() {
        super();
        this.a = new HashMap();
    }

    public final r zza(String s) {
        HashMap hashMap0 = this.a;
        if(hashMap0.containsKey(s)) {
            Callable callable0 = (Callable)hashMap0.get(s);
            try {
                return (r)callable0.call();
            }
            catch(Exception unused_ex) {
                throw new IllegalStateException("Failed to create API implementation: " + s);
            }
        }
        return r.zzc;
    }

    public final void zza(String s, Callable callable0) {
        this.a.put(s, callable0);
    }
}

