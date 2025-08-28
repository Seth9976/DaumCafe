package com.kakao.emoticon.ui.widget;

import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;

public final class k implements Animation.AnimationListener {
    public final EmoticonPullToRefreshLayout a;

    public k(EmoticonPullToRefreshLayout emoticonPullToRefreshLayout0) {
        super();
        this.a = emoticonPullToRefreshLayout0;
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationEnd(Animation animation0) {
        EmoticonPullToRefreshLayout emoticonPullToRefreshLayout0 = this.a;
        if(emoticonPullToRefreshLayout0.f) {
            emoticonPullToRefreshLayout0.u.setIndeterminate(true);
            if(emoticonPullToRefreshLayout0.z) {
                o o0 = emoticonPullToRefreshLayout0.e;
                if(o0 != null) {
                    o0.onRefresh(emoticonPullToRefreshLayout0.c);
                }
            }
        }
        else {
            emoticonPullToRefreshLayout0.u.setIndeterminate(false);
            emoticonPullToRefreshLayout0.u.setVisibility(8);
            emoticonPullToRefreshLayout0.f(emoticonPullToRefreshLayout0.x - emoticonPullToRefreshLayout0.m);
        }
        emoticonPullToRefreshLayout0.m = emoticonPullToRefreshLayout0.u.getTop();
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationRepeat(Animation animation0) {
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationStart(Animation animation0) {
    }
}

