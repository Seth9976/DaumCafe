package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.e7;
import com.google.android.gms.internal.measurement.zzs;
import java.util.List;

public final class s2 implements e7 {
    public final n2 a;

    public s2(n2 n20) {
        super();
        this.a = n20;
    }

    @Override  // com.google.android.gms.internal.measurement.e7
    public final void zza(zzs zzs0, String s, List list0, boolean z, boolean z1) {
        R1 r10;
        int v = u2.a[zzs0.ordinal()];
        n2 n20 = this.a;
        switch(v) {
            case 1: {
                r10 = n20.zzj().zzc();
                break;
            }
            case 2: {
                if(z) {
                    r10 = n20.zzj().zzm();
                }
                else if(z1) {
                    r10 = n20.zzj().zzg();
                }
                else {
                    r10 = n20.zzj().zzh();
                }
                break;
            }
            case 3: {
                if(z) {
                    r10 = n20.zzj().zzw();
                }
                else {
                    r10 = z1 ? n20.zzj().zzu() : n20.zzj().zzv();
                }
                break;
            }
            default: {
                r10 = v == 4 ? n20.zzj().zzp() : n20.zzj().zzn();
            }
        }
        switch(list0.size()) {
            case 1: {
                r10.zza(s, list0.get(0));
                return;
            }
            case 2: {
                r10.zza(s, list0.get(0), list0.get(1));
                return;
            }
            case 3: {
                r10.zza(s, list0.get(0), list0.get(1), list0.get(2));
                return;
            }
            default: {
                r10.zza(s);
            }
        }
    }
}

