package com.airbnb.lottie;

import w2.j;

public final class d implements F {
    @Override  // com.airbnb.lottie.F
    public final void onResult(Object object0) {
        if(!j.isNetworkException(((Throwable)object0))) {
            throw new IllegalStateException("Unable to parse composition", ((Throwable)object0));
        }
        w2.d.warning("Unable to load composition.", ((Throwable)object0));
    }
}

