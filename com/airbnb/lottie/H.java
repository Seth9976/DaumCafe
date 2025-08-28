package com.airbnb.lottie;

import java.lang.ref.WeakReference;

public final class h implements F {
    public final WeakReference a;

    public h(i i0) {
        super();
        this.a = new WeakReference(i0);
    }

    public void onResult(j j0) {
        i i0 = (i)this.a.get();
        if(i0 == null) {
            return;
        }
        i0.setComposition(j0);
    }

    @Override  // com.airbnb.lottie.F
    public void onResult(Object object0) {
        this.onResult(((j)object0));
    }
}

