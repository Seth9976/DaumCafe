package com.bumptech.glide.load.data;

import W2.r;
import java.util.HashMap;

public final class j {
    public final HashMap a;
    public static final h b;

    static {
        j.b = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public j() {
        super();
        this.a = new HashMap();
    }

    public g build(Object object0) {
        g g0;
        __monitor_enter(this);
        try {
            r.checkNotNull(object0);
            Class class0 = object0.getClass();
            f f0 = (f)this.a.get(class0);
            if(f0 == null) {
                for(Object object1: this.a.values()) {
                    f f1 = (f)object1;
                    if(f1.getDataClass().isAssignableFrom(object0.getClass())) {
                        f0 = f1;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            if(f0 == null) {
                f0 = j.b;
            }
            g0 = f0.build(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return g0;
    }

    public void register(f f0) {
        __monitor_enter(this);
        try {
            Class class0 = f0.getDataClass();
            this.a.put(class0, f0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

