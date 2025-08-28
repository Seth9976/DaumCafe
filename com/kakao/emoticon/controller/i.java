package com.kakao.emoticon.controller;

import V6.g;

public final class i implements g {
    public final l a;

    public i(l l0) {
        super();
        this.a = l0;
    }

    @Override  // V6.g
    public final void onRemove(String s) {
        l.access$getTabAdapter$p(this.a).onItemDismiss(s);
    }
}

