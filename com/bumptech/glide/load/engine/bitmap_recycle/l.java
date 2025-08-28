package com.bumptech.glide.load.engine.bitmap_recycle;

import W2.r;
import android.util.Log;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

public final class l implements b {
    public final h a;
    public final k b;
    public final HashMap c;
    public final HashMap d;
    public final int e;
    public int f;

    public l() {
        super();
        this.a = new h();
        this.b = new k();  // 初始化器: Lcom/bumptech/glide/load/engine/bitmap_recycle/c;-><init>()V
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = 0x400000;
    }

    public l(int v) {
        super();
        this.a = new h();
        this.b = new k();  // 初始化器: Lcom/bumptech/glide/load/engine/bitmap_recycle/c;-><init>()V
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = v;
    }

    public final void a(int v, Class class0) {
        NavigableMap navigableMap0 = this.e(class0);
        Integer integer0 = (Integer)navigableMap0.get(v);
        if(integer0 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + v + ", this: " + this);
        }
        if(((int)integer0) == 1) {
            navigableMap0.remove(v);
            return;
        }
        navigableMap0.put(v, ((int)(((int)integer0) - 1)));
    }

    public final void b(int v) {
        while(this.f > v) {
            Object object0 = this.a.removeLast();
            r.checkNotNull(object0);
            a a0 = this.c(object0.getClass());
            int v1 = this.f;
            int v2 = a0.getArrayLength(object0);
            this.f = v1 - a0.getElementSizeInBytes() * v2;
            this.a(a0.getArrayLength(object0), object0.getClass());
            if(Log.isLoggable(a0.getTag(), 2)) {
                Log.v(a0.getTag(), "evicted: " + a0.getArrayLength(object0));
            }
        }
    }

    public final a c(Class class0) {
        HashMap hashMap0 = this.d;
        a a0 = (a)hashMap0.get(class0);
        if(a0 == null) {
            if(class0.equals(int[].class)) {
                a0 = new i();
            }
            else if(class0.equals(byte[].class)) {
                a0 = new f();
            }
            else {
                throw new IllegalArgumentException("No array pool found for: " + class0.getSimpleName());
            }
            hashMap0.put(class0, a0);
            return a0;
        }
        return a0;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.b
    public void clearMemory() {
        __monitor_enter(this);
        try {
            this.b(0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final Object d(j j0, Class class0) {
        a a0 = this.c(class0);
        Object object0 = this.a.get(j0);
        if(object0 != null) {
            int v = this.f;
            int v1 = a0.getArrayLength(object0);
            this.f = v - a0.getElementSizeInBytes() * v1;
            this.a(a0.getArrayLength(object0), class0);
        }
        if(object0 == null) {
            if(Log.isLoggable(a0.getTag(), 2)) {
                Log.v(a0.getTag(), "Allocated " + j0.b + " bytes");
            }
            return a0.newArray(j0.b);
        }
        return object0;
    }

    public final NavigableMap e(Class class0) {
        HashMap hashMap0 = this.c;
        NavigableMap navigableMap0 = (NavigableMap)hashMap0.get(class0);
        if(navigableMap0 == null) {
            navigableMap0 = new TreeMap();
            hashMap0.put(class0, navigableMap0);
        }
        return navigableMap0;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.b
    public Object get(int v, Class class0) {
        Object object0;
        j j0;
        __monitor_enter(this);
        try {
            Integer integer0 = (Integer)this.e(class0).ceilingKey(v);
            if(integer0 == null || this.f != 0 && this.e / this.f < 2 && ((int)integer0) > v * 8) {
                k k1 = this.b;
                q q1 = (q)k1.a.poll();
                if(q1 == null) {
                    q1 = k1.a();
                }
                j0 = (j)q1;
                j0.b = v;
            }
            else {
                k k0 = this.b;
                int v1 = (int)integer0;
                q q0 = (q)k0.a.poll();
                if(q0 == null) {
                    q0 = k0.a();
                }
                j0 = (j)q0;
                j0.b = v1;
            }
            j0.c = class0;
            object0 = this.d(j0, class0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return object0;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.b
    public Object getExact(int v, Class class0) {
        Object object0;
        __monitor_enter(this);
        try {
            k k0 = this.b;
            q q0 = (q)k0.a.poll();
            if(q0 == null) {
                q0 = k0.a();
            }
            ((j)q0).b = v;
            ((j)q0).c = class0;
            object0 = this.d(((j)q0), class0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return object0;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.b
    public void put(Object object0) {
        __monitor_enter(this);
        try {
            Class class0 = object0.getClass();
            a a0 = this.c(class0);
            int v = a0.getArrayLength(object0);
            int v1 = a0.getElementSizeInBytes() * v;
            if(v1 <= this.e / 2) {
                k k0 = this.b;
                q q0 = (q)k0.a.poll();
                if(q0 == null) {
                    q0 = k0.a();
                }
                ((j)q0).b = v;
                ((j)q0).c = class0;
                this.a.put(((j)q0), object0);
                NavigableMap navigableMap0 = this.e(class0);
                Integer integer0 = (Integer)navigableMap0.get(((j)q0).b);
                navigableMap0.put(((j)q0).b, ((int)(integer0 == null ? 1 : ((int)integer0) + 1)));
                this.f += v1;
                this.b(this.e);
                goto label_22;
            }
            goto label_24;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_22:
        __monitor_exit(this);
        return;
    label_24:
        __monitor_exit(this);
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.b
    @Deprecated
    public void put(Object object0, Class class0) {
        this.put(object0);
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.b
    public void trimMemory(int v) {
        __monitor_enter(this);
        try {
            if(v >= 40) {
                this.clearMemory();
            }
            else if(v >= 20 || v == 15) {
                this.b(this.e / 2);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

