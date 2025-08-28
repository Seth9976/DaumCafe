package com.bumptech.glide.load.resource.bitmap;

import U2.c;
import U2.d;
import U2.e;
import U2.k;
import com.bumptech.glide.v;

public final class g extends v {
    public g() {
        super();
    }

    public g crossFade() {
        return this.crossFade(new d());
    }

    public g crossFade(int v) {
        return this.crossFade(new d(v));
    }

    public g crossFade(d d0) {
        return this.transitionUsing(d0.build());
    }

    public g crossFade(e e0) {
        return this.transitionUsing(e0);
    }

    // 去混淆评级： 低(20)
    @Override  // com.bumptech.glide.v
    public boolean equals(Object object0) {
        return object0 instanceof g && super.equals(object0);
    }

    @Override  // com.bumptech.glide.v
    public int hashCode() {
        return super.hashCode();
    }

    public g transitionUsing(k k0) {
        return (g)this.transition(new c(k0));
    }

    public static g with(k k0) {
        return (g)new g().transition(k0);
    }

    public static g withCrossFade() {
        return new g().crossFade();
    }

    public static g withCrossFade(int v) {
        return new g().crossFade(v);
    }

    public static g withCrossFade(d d0) {
        return new g().crossFade(d0);
    }

    public static g withCrossFade(e e0) {
        return new g().crossFade(e0);
    }

    public static g withWrapped(k k0) {
        return new g().transitionUsing(k0);
    }
}

