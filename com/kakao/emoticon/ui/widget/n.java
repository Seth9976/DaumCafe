package com.kakao.emoticon.ui.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

public final class n extends Animation {
    public final EmoticonPullToRefreshLayout b;

    public n(EmoticonPullToRefreshLayout emoticonPullToRefreshLayout0) {
        this.b = emoticonPullToRefreshLayout0;
        super();
    }

    @Override  // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation0) {
        int v = this.b.w + ((int)(((float)(this.b.x - this.b.w)) * f));
        int v1 = this.b.u.getTop();
        this.b.f(v - v1);
    }
}

