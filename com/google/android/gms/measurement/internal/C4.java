package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.M6;
import com.google.android.gms.internal.measurement.W5;

public final class c4 implements Runnable {
    public final boolean b;
    public final Uri c;
    public final String d;
    public final String e;
    public final Y3 f;

    public c4(Y3 y30, boolean z, Uri uri0, String s, String s1) {
        super();
        this.b = z;
        this.c = uri0;
        this.d = s;
        this.e = s1;
        this.f = y30;
    }

    @Override
    public final void run() {
        Bundle bundle0;
        Uri uri0 = this.c;
        String s = this.e;
        o3 o30 = this.f.b;
        o30.zzt();
        try {
            H5 h50 = o30.zzq();
            boolean z = M6.zza() && o30.zze().zza(D.zzbx);
            boolean z1 = W5.zza() && o30.zze().zza(D.zzcs);
            if(TextUtils.isEmpty(s)) {
                bundle0 = null;
            }
            else if(!s.contains("gclid") && (!z1 || !s.contains("gbraid")) && !s.contains("utm_campaign") && !s.contains("utm_source") && !s.contains("utm_medium") && !s.contains("utm_id") && !s.contains("dclid") && !s.contains("srsltid") && (!z || !s.contains("sfmc_id"))) {
                h50.zzj().zzc().zza("Activity created with data \'referrer\' without required params");
                bundle0 = null;
            }
            else {
                bundle0 = h50.g(Uri.parse(("https://google.com/search?" + s)), z, z1);
                if(bundle0 != null) {
                    bundle0.putString("_cis", "referrer");
                }
            }
            String s1 = this.d;
            K5 k50 = o30.n;
            if(this.b) {
                Bundle bundle1 = o30.zzq().g(uri0, M6.zza() && o30.zze().zza(D.zzbx), W5.zza() && o30.zze().zza(D.zzcs));
                if(bundle1 != null) {
                    bundle1.putString("_cis", "intent");
                    if(!bundle1.containsKey("gclid") && bundle0 != null && bundle0.containsKey("gclid")) {
                        bundle1.putString("_cer", "gclid=" + bundle0.getString("gclid"));
                    }
                    o30.o(s1, "_cmp", bundle1);
                    k50.a(s1, bundle1);
                }
            }
            if(!TextUtils.isEmpty(s)) {
                o30.zzj().zzc().zza("Activity created with referrer", s);
                if(o30.zze().zza(D.zzbi)) {
                    if(bundle0 == null) {
                        o30.zzj().zzc().zza("Referrer does not contain valid parameters", s);
                    }
                    else {
                        o30.o(s1, "_cmp", bundle0);
                        k50.a(s1, bundle0);
                    }
                    o30.zza("auto", "_ldl", null, true);
                    return;
                }
                if(!s.contains("gclid") || !s.contains("utm_campaign") && !s.contains("utm_source") && !s.contains("utm_medium") && !s.contains("utm_term") && !s.contains("utm_content")) {
                    o30.zzj().zzc().zza("Activity created with data \'referrer\' without required params");
                    return;
                }
                if(!TextUtils.isEmpty(s)) {
                    o30.zza("auto", "_ldl", s, true);
                }
            }
        }
        catch(RuntimeException runtimeException0) {
            o30.zzj().zzg().zza("Throwable caught in handleReferrerForOnActivityCreated", runtimeException0);
        }
    }
}

