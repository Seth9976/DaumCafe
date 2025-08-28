package com.kakao.emoticon.ui.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

public final class m extends Animation {
    public final EmoticonPullToRefreshLayout b;

    public m(EmoticonPullToRefreshLayout emoticonPullToRefreshLayout0) {
        this.b = emoticonPullToRefreshLayout0;
        super();
    }

    @Override  // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation0) {
        EmoticonPullToRefreshLayout emoticonPullToRefreshLayout0 = this.b;
        int v = emoticonPullToRefreshLayout0.c;
        if(v == 1) {
            emoticonPullToRefreshLayout0.f(emoticonPullToRefreshLayout0.w + ((int)(((float)(((int)(emoticonPullToRefreshLayout0.y - ((float)Math.abs(emoticonPullToRefreshLayout0.x)))) - emoticonPullToRefreshLayout0.w)) * f)) - emoticonPullToRefreshLayout0.u.getTop());
            return;
        }
        if(v == 2) {
            emoticonPullToRefreshLayout0.f(emoticonPullToRefreshLayout0.w + ((int)(((float)(emoticonPullToRefreshLayout0.x - ((int)emoticonPullToRefreshLayout0.y) - emoticonPullToRefreshLayout0.w)) * f)) - emoticonPullToRefreshLayout0.u.getTop());
        }
    }
}

