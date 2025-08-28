package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

public final class C3 implements Runnable {
    public final o3 b;

    public C3(o3 o30) {
        super();
        this.b = o30;
    }

    @Override
    public final void run() {
        K5 k50 = this.b.n;
        D2 d20 = k50.a;
        d20.zzl().zzt();
        if(k50.b()) {
            if(k50.c()) {
                d20.zzn().zzr.zza(null);
                Bundle bundle0 = new Bundle();
                bundle0.putString("source", "(not set)");
                bundle0.putString("medium", "(not set)");
                bundle0.putString("_cis", "intent");
                bundle0.putLong("_cc", 1L);
                d20.zzp().o("auto", "_cmpx", bundle0);
            }
            else {
                String s = d20.zzn().zzr.zza();
                if(TextUtils.isEmpty(s)) {
                    d20.zzj().zzm().zza("Cache still valid but referrer not found");
                }
                else {
                    long v = d20.zzn().zzs.zza();
                    Uri uri0 = Uri.parse(s);
                    Bundle bundle1 = new Bundle();
                    Pair pair0 = new Pair(uri0.getPath(), bundle1);
                    for(Object object0: uri0.getQueryParameterNames()) {
                        bundle1.putString(((String)object0), uri0.getQueryParameter(((String)object0)));
                    }
                    ((Bundle)pair0.second).putLong("_cc", (v / 3600000L - 1L) * 3600000L);
                    String s1 = pair0.first == null ? "app" : ((String)pair0.first);
                    d20.zzp().o(s1, "_cmp", ((Bundle)pair0.second));
                }
                d20.zzn().zzr.zza(null);
            }
            d20.zzn().zzs.zza(0L);
        }
    }
}

