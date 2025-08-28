package com.airbnb.lottie;

import java.lang.ref.WeakReference;

public final class g implements F {
    public final WeakReference a;

    public g(i i0) {
        super();
        this.a = new WeakReference(i0);
    }

    @Override  // com.airbnb.lottie.F
    public void onResult(Object object0) {
        this.onResult(((Throwable)object0));
    }

    public void onResult(Throwable throwable0) {
        i i0 = (i)this.a.get();
        if(i0 == null) {
            return;
        }
        int v = i0.e;
        if(v != 0) {
            i0.setImageResource(v);
        }
        F f0 = i0.d;
        if(f0 == null) {
            f0 = i.o;
        }
        f0.onResult(throwable0);
    }
}

