package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;
import java.util.TreeSet;

public final class r3 implements Runnable {
    public final o3 b;
    public final Bundle c;

    public r3(o3 o30, Bundle bundle0) {
        super();
        this.b = o30;
        this.c = bundle0;
    }

    @Override
    public final void run() {
        Q3 q30;
        o3 o30 = this.b;
        Bundle bundle0 = this.c;
        if(bundle0 == null) {
            b2 b20 = o30.zzk();
            Bundle bundle1 = new Bundle();
            b20.zzt.zza(bundle1);
            return;
        }
        Bundle bundle2 = o30.zzk().zzt.zza();
        Iterator iterator0 = bundle0.keySet().iterator();
        while(true) {
            boolean z = iterator0.hasNext();
            q30 = o30.s;
            if(!z) {
                break;
            }
            Object object0 = iterator0.next();
            String s = (String)object0;
            Object object1 = bundle0.get(s);
            if(object1 != null && !(object1 instanceof String) && !(object1 instanceof Long) && !(object1 instanceof Double)) {
                o30.zzq();
                if(H5.u(object1)) {
                    o30.zzq();
                    H5.zza(q30, 27, null, null, 0);
                }
                o30.zzj().zzv().zza("Invalid default event parameter type. Name, value", s, object1);
            }
            else if(H5.L(s)) {
                o30.zzj().zzv().zza("Invalid default event parameter name. Name", s);
            }
            else if(object1 == null) {
                bundle2.remove(s);
            }
            else if(o30.zzq().x("param", s, o30.zze().a(null, false), object1)) {
                o30.zzq().m(bundle2, s, object1);
            }
        }
        o30.zzq();
        int v = o30.zze().zzg();
        if(bundle2.size() > v) {
            int v1 = 0;
            for(Object object2: new TreeSet(bundle2.keySet())) {
                String s1 = (String)object2;
                ++v1;
                if(v1 > v) {
                    bundle2.remove(s1);
                }
            }
            o30.zzq();
            H5.zza(q30, 26, null, null, 0);
            o30.zzj().zzv().zza("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        o30.zzk().zzt.zza(bundle2);
        o30.zzo().zza(bundle2);
    }
}

