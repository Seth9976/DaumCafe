package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public final class r2 implements s2 {
    public final AtomicBoolean a;
    public HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public Object g;
    public boolean h;
    public final String[] i;
    public final x2 j;

    public r2() {
        super();
        this.a = new AtomicBoolean();
        this.b = null;
        this.c = new HashMap(16, 1.0f);
        this.d = new HashMap(16, 1.0f);
        this.e = new HashMap(16, 1.0f);
        this.f = new HashMap(16, 1.0f);
        this.g = null;
        this.h = false;
        this.i = new String[0];
        this.j = new x2();
    }

    @Override  // com.google.android.gms.internal.measurement.s2
    public final String zza(ContentResolver contentResolver0, String s, String s1) {
        String s4;
        HashMap hashMap0;
        String s2;
        if(contentResolver0 == null) {
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        int v = 0;
        __monitor_enter(this);
        try {
            if(this.b == null) {
                this.a.set(false);
                this.b = new HashMap(16, 1.0f);
                this.g = new Object();
                t2 t20 = new t2(this);
                contentResolver0.registerContentObserver(q2.zza, true, t20);
            }
            else if(this.a.getAndSet(false)) {
                this.b.clear();
                this.c.clear();
                this.d.clear();
                this.e.clear();
                this.f.clear();
                this.g = new Object();
                this.h = false;
            }
            Object object0 = this.g;
            s2 = null;
            if(!this.b.containsKey(s)) {
                String[] arr_s = this.i;
                while(true) {
                    if(v >= arr_s.length) {
                        goto label_48;
                    }
                    if(!s.startsWith(arr_s[v])) {
                        ++v;
                        continue;
                    }
                    if(!this.h) {
                        try {
                            hashMap0 = (HashMap)this.j.zza(contentResolver0, this.i, u2.zza);
                        }
                        catch(zzgb unused_ex) {
                            goto label_40;
                        }
                        if(!hashMap0.isEmpty()) {
                            Set set0 = hashMap0.keySet();
                            set0.removeAll(this.c.keySet());
                            set0.removeAll(this.d.keySet());
                            set0.removeAll(this.e.keySet());
                            set0.removeAll(this.f.keySet());
                        }
                        if(!hashMap0.isEmpty()) {
                            if(this.b.isEmpty()) {
                                this.b = hashMap0;
                            }
                            else {
                                this.b.putAll(hashMap0);
                            }
                        }
                        this.h = true;
                    label_40:
                        if(this.b.containsKey(s)) {
                            String s3 = (String)this.b.get(s);
                            if(s3 != null) {
                                s2 = s3;
                            }
                            goto label_44;
                        }
                    }
                    goto label_46;
                }
            }
            goto label_62;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_44:
        __monitor_exit(this);
        return s2;
    label_46:
        __monitor_exit(this);
        return null;
    label_48:
        __monitor_exit(this);
        try {
            s4 = this.j.zza(contentResolver0, s);
        }
        catch(zzgb unused_ex) {
            return null;
        }
        if(s4 != null && s4.equals(null)) {
            s4 = null;
        }
        __monitor_enter(this);
        try {
            if(object0 == this.g) {
                this.b.put(s, s4);
            }
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
        __monitor_exit(this);
        try {
            return s4 == null ? null : s4;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
        try {
        label_62:
            String s5 = (String)this.b.get(s);
            if(s5 != null) {
                s2 = s5;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return s2;
    }
}

