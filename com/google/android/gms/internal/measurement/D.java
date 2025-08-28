package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class d {
    public e a;
    public e b;
    public ArrayList c;

    public d() {
        super();
        this.a = new e("", 0L, null);
        this.b = new e("", 0L, null);
        this.c = new ArrayList();
    }

    @Override
    public final Object clone() {
        e e0 = (e)this.a.clone();
        Object object0 = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        object0.a = e0;
        object0.b = (e)e0.clone();
        object0.c = new ArrayList();
        for(Object object1: this.c) {
            object0.c.add(((e)((e)object1).clone()));
        }
        return object0;
    }

    public final e zza() {
        return this.a;
    }

    public final void zza(e e0) {
        this.a = e0;
        this.b = (e)e0.clone();
        this.c.clear();
    }

    public final void zza(String s, long v, Map map0) {
        HashMap hashMap0 = new HashMap();
        for(Object object0: map0.keySet()) {
            hashMap0.put(((String)object0), e.zza(((String)object0), this.a.zza(((String)object0)), map0.get(((String)object0))));
        }
        e e0 = new e(s, v, hashMap0);
        this.c.add(e0);
    }

    public final e zzb() {
        return this.b;
    }

    public final void zzb(e e0) {
        this.b = e0;
    }

    public final List zzc() {
        return this.c;
    }
}

