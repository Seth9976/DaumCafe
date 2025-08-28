package com.kakao.emoticon.controller;

import S6.g;
import kotlin.jvm.internal.A;

public final class k implements f {
    public final l a;

    public k(l l0) {
        super();
        this.a = l0;
    }

    @Override  // com.kakao.emoticon.controller.f
    public void onReloadClicked() {
        l.access$syncEmoticons(this.a);
    }

    @Override  // com.kakao.emoticon.controller.f
    public void onRootViewAttached() {
        g g0 = l.access$getEmoticonUpdateListener$p(this.a);
        EmoticonManager.INSTANCE.setEmoticonUpdateListener(g0);
        l.access$keyboardUpdateIfNeeded(this.a);
    }

    @Override  // com.kakao.emoticon.controller.f
    public void onRootViewDetached() {
        l l0 = this.a;
        if(l.access$getGuideView$p(l0) != null) {
            c c0 = c.getInstance();
            A.checkNotNullExpressionValue(c0, "EmoticonPreference.getInstance()");
            c0.c.edit().putBoolean("normal_cp_guide_displayed", true).apply();
            l.access$hideGuideView(l0, false);
        }
    }

    @Override  // com.kakao.emoticon.controller.f
    public void onWindowFocusChanged(boolean z) {
        if(z) {
            l.access$keyboardUpdateIfNeeded(this.a);
        }
    }
}

