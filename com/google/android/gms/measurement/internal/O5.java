package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.net.Uri.Builder;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.O6;
import com.google.android.gms.internal.measurement.y1;
import java.util.HashMap;
import y4.f;

public final class o5 extends m5 {
    public final Uri.Builder a(String s) {
        n2 n20 = this.zzm();
        n20.zzt();
        n20.o(s);
        String s1 = (String)n20.l.get(s);
        Uri.Builder uri$Builder0 = new Uri.Builder();
        uri$Builder0.scheme(this.zze().zzd(s, D.zzaw));
        if(TextUtils.isEmpty(s1)) {
            uri$Builder0.authority(this.zze().zzd(s, D.zzax));
        }
        else {
            uri$Builder0.authority(s1 + "." + this.zze().zzd(s, D.zzax));
        }
        uri$Builder0.path(this.zze().zzd(s, D.zzay));
        return uri$Builder0;
    }

    public final String b(String s) {
        n2 n20 = this.zzm();
        n20.zzt();
        n20.o(s);
        String s1 = (String)n20.l.get(s);
        if(!TextUtils.isEmpty(s1)) {
            Uri uri0 = Uri.parse(((String)D.zzq.zza(null)));
            Uri.Builder uri$Builder0 = uri0.buildUpon();
            uri$Builder0.authority(s1 + "." + uri0.getAuthority());
            return uri$Builder0.build().toString();
        }
        return (String)D.zzq.zza(null);
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final A5 g_() {
        return super.g_();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    public final t5 zzb(String s) {
        if(O6.zza() && this.zze().zza(D.zzbs)) {
            t5 t50 = null;
            this.zzj().zzp().zza("sgtm feature flag enabled.");
            Z1 z10 = this.zzh().zzd(s);
            if(z10 == null) {
                return new t5(this.b(s));
            }
            if(z10.zzan()) {
                this.zzj().zzp().zza("sgtm upload enabled in manifest.");
                y1 y10 = this.zzm().j(z10.zzx());
                if(y10 != null && y10.zzr()) {
                    String s1 = y10.zzh().zzd();
                    if(!TextUtils.isEmpty(s1)) {
                        String s2 = y10.zzh().zzc();
                        this.zzj().zzp().zza("sgtm configured with upload_url, server_info", s1, (TextUtils.isEmpty(s2) ? "Y" : "N"));
                        if(TextUtils.isEmpty(s2)) {
                            t50 = new t5(s1);
                            return t50 == null ? new t5(this.b(s)) : t50;
                        }
                        HashMap hashMap0 = new HashMap();
                        hashMap0.put("x-google-sgtm-server-info", s2);
                        t5 t51 = new t5();  // 初始化器: Ljava/lang/Object;-><init>()V
                        t51.a = s1;
                        t51.b = hashMap0;
                        t50 = t51;
                    }
                }
            }
            return t50 == null ? new t5(this.b(s)) : t50;
        }
        return new t5(this.b(s));
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final f zzb() {
        return super.zzb();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final e zzd() {
        return super.zzd();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final h zze() {
        return super.zze();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w zzf() {
        return super.zzf();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final N5 zzg() {
        return super.zzg();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final k zzh() {
        return super.zzh();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final O1 zzi() {
        return super.zzi();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final P1 zzj() {
        return super.zzj();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final b2 zzk() {
        return super.zzk();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w2 zzl() {
        return super.zzl();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final n2 zzm() {
        return super.zzm();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final S4 zzn() {
        return super.zzn();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final o5 zzo() {
        return super.zzo();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final H5 zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzr() {
        super.zzr();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzs() {
        super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzt() {
        super.zzt();
    }
}

