package com.airbnb.lottie;

import java.util.concurrent.atomic.AtomicBoolean;

public final class o implements F {
    public final int a;
    public final String b;
    public final AtomicBoolean c;

    public o(String s, AtomicBoolean atomicBoolean0, int v) {
        this.a = v;
        this.b = s;
        this.c = atomicBoolean0;
        super();
    }

    @Override  // com.airbnb.lottie.F
    public final void onResult(Object object0) {
        if(this.a != 0) {
            Throwable throwable0 = (Throwable)object0;
            r.a.remove(this.b);
            this.c.set(true);
            if(r.a.size() == 0) {
                r.e();
            }
            return;
        }
        j j0 = (j)object0;
        r.a.remove(this.b);
        this.c.set(true);
        if(r.a.size() == 0) {
            r.e();
        }
    }
}

