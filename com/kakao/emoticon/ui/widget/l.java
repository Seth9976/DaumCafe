package com.kakao.emoticon.ui.widget;

import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;

public final class l implements Animation.AnimationListener {
    public final k a;
    public final EmoticonPullToRefreshLayout b;

    public l(EmoticonPullToRefreshLayout emoticonPullToRefreshLayout0, k k0) {
        super();
        this.b = emoticonPullToRefreshLayout0;
        this.a = k0;
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationEnd(Animation animation0) {
        this.b.s = false;
        k k0 = this.a;
        if(k0 != null) {
            k0.onAnimationEnd(animation0);
        }
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationRepeat(Animation animation0) {
        k k0 = this.a;
        if(k0 != null) {
            k0.onAnimationRepeat(animation0);
        }
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationStart(Animation animation0) {
        this.b.s = true;
        k k0 = this.a;
        if(k0 != null) {
            k0.onAnimationStart(animation0);
        }
    }
}

