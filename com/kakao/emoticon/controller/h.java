package com.kakao.emoticon.controller;

import S6.g;

public final class h implements g {
    public final l a;

    public h(l l0) {
        super();
        this.a = l0;
    }

    @Override  // S6.g
    public final void onSessionUpdated() {
        l l0 = this.a;
        if(!l.access$isDestroy$p(l0)) {
            l.access$syncEmoticons(l0);
        }
    }
}

