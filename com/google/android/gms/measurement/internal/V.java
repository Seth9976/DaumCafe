package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.compose.ui.contentcapture.a;
import java.util.Iterator;
import u4.s;

public final class v {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final zzaz f;

    public v(D2 d20, String s, String s1, String s2, long v, long v1, zzaz zzaz0) {
        super();
        s.checkNotEmpty(s1);
        s.checkNotEmpty(s2);
        s.checkNotNull(zzaz0);
        this.a = s1;
        this.b = s2;
        if(TextUtils.isEmpty(s)) {
            s = null;
        }
        this.c = s;
        this.d = v;
        this.e = v1;
        if(v1 != 0L && v1 > v) {
            d20.zzj().zzu().zza("Event created with reverse previous/current timestamps. appId, name", P1.c(s1), P1.c(s2));
        }
        this.f = zzaz0;
    }

    public v(D2 d20, String s, String s1, String s2, long v, Bundle bundle0) {
        super();
        zzaz zzaz0;
        s.checkNotEmpty(s1);
        s.checkNotEmpty(s2);
        this.a = s1;
        this.b = s2;
        if(TextUtils.isEmpty(s)) {
            s = null;
        }
        this.c = s;
        this.d = v;
        this.e = 0L;
        if(bundle0 == null || bundle0.isEmpty()) {
            zzaz0 = new zzaz(new Bundle());
        }
        else {
            Bundle bundle1 = new Bundle(bundle0);
            Iterator iterator0 = bundle1.keySet().iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                String s3 = (String)object0;
                if(s3 == null) {
                    d20.zzj().zzg().zza("Param name can\'t be null");
                    iterator0.remove();
                }
                else {
                    Object object1 = d20.zzt().D(bundle1.get(s3), s3);
                    if(object1 == null) {
                        d20.zzj().zzu().zza("Param value can\'t be null", d20.zzk().f(s3));
                        iterator0.remove();
                    }
                    else {
                        d20.zzt().m(bundle1, s3, object1);
                    }
                }
            }
            zzaz0 = new zzaz(bundle1);
        }
        this.f = zzaz0;
    }

    public final v a(D2 d20, long v) {
        return new v(d20, this.c, this.a, this.b, this.d, v, this.f);
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Event{appId=\'");
        stringBuilder0.append(this.a);
        stringBuilder0.append("\', name=\'");
        return a.t(stringBuilder0, this.b, "\', params=", String.valueOf(this.f), "}");
    }
}

