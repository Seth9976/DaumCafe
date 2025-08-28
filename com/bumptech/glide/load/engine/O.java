package com.bumptech.glide.load.engine;

import D2.m;
import D2.r;
import D2.t;
import android.os.Build.VERSION;
import v.N;
import v.S;

public class o {
    public Object a;
    public Object b;
    public Object c;
    public static o d;

    public o() {
        super();
        this.a = new S();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public o(N n0) {
        super();
        this.c = n0;
    }

    public void a(E e0, r r0) {
        try {
            e0.getDiskCache().put(((m)this.a), new h(((t)this.b), ((W)this.c), r0));
        }
        catch(Throwable throwable0) {
            ((W)this.c).a();
            throw throwable0;
        }
        ((W)this.c).a();
    }

    public static void b() {
        if(Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}

