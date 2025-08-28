package com.airbnb.lottie.parser.moshi;

public final class f {
    public l a;

    public l next() {
        l l4;
        l l0 = this.a;
        if(l0 == null) {
            return null;
        }
        l l1 = l0.b;
        l0.b = null;
        for(l l2 = l0.d; true; l2 = l1.c) {
            l l3 = l1;
            l1 = l2;
            l4 = l3;
            if(l1 == null) {
                break;
            }
            l1.b = l4;
        }
        this.a = l4;
        return l0;
    }
}

