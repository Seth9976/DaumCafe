package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class B extends AnimatorListenerAdapter {
    public final D b;

    public B(D d0) {
        this.b = d0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        D d0 = this.b;
        if(d0.c == animator0) {
            d0.c = null;
        }
    }
}

