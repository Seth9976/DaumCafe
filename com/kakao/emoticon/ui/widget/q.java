package com.kakao.emoticon.ui.widget;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;

public final class q implements View.OnAttachStateChangeListener {
    public final s b;

    public q(s s0) {
        super();
        this.b = s0;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        this.b.stopAnimation();
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        this.b.clearView();
    }
}

