package com.google.android.gms.internal.measurement;

public final class l4 implements s4 {
    public s4[] a;

    @Override  // com.google.android.gms.internal.measurement.s4
    public final p4 zza(Class class0) {
        s4[] arr_s4 = this.a;
        for(int v = 0; v < arr_s4.length; ++v) {
            s4 s40 = arr_s4[v];
            if(s40.zzb(class0)) {
                return s40.zza(class0);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: " + class0.getName());
    }

    @Override  // com.google.android.gms.internal.measurement.s4
    public final boolean zzb(Class class0) {
        s4[] arr_s4 = this.a;
        for(int v = 0; v < arr_s4.length; ++v) {
            if(arr_s4[v].zzb(class0)) {
                return true;
            }
        }
        return false;
    }
}

