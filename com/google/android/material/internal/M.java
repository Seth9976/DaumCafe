package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class m extends AnimatorListenerAdapter {
    public final n b;

    public m(n n0) {
        this.b = n0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.b.b.setVisibility(8);
    }
}

